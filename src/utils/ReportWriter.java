package utils;

import crawler.CrawlResult;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Collection;

public class ReportWriter {
    public static void generateReport(Collection<CrawlResult> crawlResults) {
        try (FileWriter writer = new FileWriter("crawler_report.txt")) {
            for (CrawlResult result : crawlResults) {
                writer.write(result.toString() + "\n");
            }
            System.out.println("Report generated: crawler_report.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
