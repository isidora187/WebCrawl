package crawler;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import java.util.ArrayList;
import java.util.List;

public class LinkExtractor {
    /**
     * This method extracts all the hyperlinks from a famnit webpage.
     *
     * @param url The URL of the webpage to crawl and extract links from.
     * @return A list of strings, where each string is a URL of a link found on the webpage.
     * @throws Exception If there is an error while connecting to the URL or parsing the page, an exception will be thrown.
     */
    public static List<String> extractLinks(String url) throws Exception {

        List<String> links = new ArrayList<>();

        Document doc = Jsoup.connect(url).get();


        Elements anchorTags = doc.select("a[href]");

        anchorTags.forEach(tag -> links.add(tag.absUrl("href")));
        return links;
        // Return the list of links extracted from the webpage
    }
}
