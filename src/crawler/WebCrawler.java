package crawler;

import utils.URLValidator;
import utils.ReportWriter;

import java.util.List;
import java.util.Queue;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class WebCrawler {
    private final String domain;
    private final ConcurrentLinkedQueue<CrawlResult> crawlResults = new ConcurrentLinkedQueue<>();
    private final Queue<String> linksToVisit = new ConcurrentLinkedQueue<>();
    private final ExecutorService executor = Executors.newFixedThreadPool(5);
    private final AtomicInteger activeTasks = new AtomicInteger(0);

    public WebCrawler(String startUrl) {
        this.domain = URLValidator.getDomain(startUrl);
        linksToVisit.add(startUrl);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (!crawlResults.isEmpty()) {
                ReportWriter.generateReport(crawlResults);
                System.out.println("Report generated during shutdown.");
            } else {
                System.out.println("No links were visited. Report not generated.");
            }
        }));
    }

    public void start() {
        submitNextTasks();
        waitForCompletion();
        executor.shutdown();
        ReportWriter.generateReport(crawlResults);
    }

    private void submitNextTasks() {
        while (!linksToVisit.isEmpty() && activeTasks.get() < 5) {
            String url = linksToVisit.poll();
            if (url == null || crawlResults.stream().anyMatch(r -> r.getUrl().equals(url))) {
                continue;
            }
            activeTasks.incrementAndGet();

            executor.submit(() -> {
                try {
                    crawl(url);
                } finally {
                    activeTasks.decrementAndGet();
                    submitNextTasks();
                }
            });
        }
    }

    private void waitForCompletion() {
        while (activeTasks.get() > 0 || !linksToVisit.isEmpty()) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private void crawl(String url) {
        try {
            System.out.println("[" + Thread.currentThread().getName() + "] Crawling: " + url);
            List<String> links = LinkExtractor.extractLinks(url);

            // Mark this URL as successfully crawled
            crawlResults.add(new CrawlResult(url, true, null));

            for (String link : links) {
                if (URLValidator.isSameDomain(link, domain) && crawlResults.stream().noneMatch(r -> r.getUrl().equals(link))) {
                    linksToVisit.add(link);
                }
            }
        } catch (Exception e) {
            System.err.println("[" + Thread.currentThread().getName() + "] Error crawling: " + url + " - " + e.getMessage());
            // Record failure with error message
            crawlResults.add(new CrawlResult(url, false, e.getMessage()));
        }
    }
}
