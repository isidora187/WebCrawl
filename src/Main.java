import crawler.WebCrawler;

public class Main {
    /**
     * The main method is the entry point of the program.
     * It initializes the WebCrawler with a starting URL and starts the crawling process.
     */
    public static void main(String[] args) {
        // Define the starting URL for the crawler.
        String startUrl = "https://www.famnit.upr.si";
        WebCrawler crawler = new WebCrawler(startUrl);
        crawler.start();
    }
}