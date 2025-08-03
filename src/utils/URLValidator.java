package utils;

import java.net.URI;

public class URLValidator {

    public static String getDomain(String url) {
        try {
            // Use the URI class to parse the URL string into a URI object
            URI uri = new URI(url);
            // Retrieve the domain part of the URI using the getHost() method
            return uri.getHost();
        } catch (Exception e) {
            // If an error occurs while parsing the URL, return null
            // This can happen if the URL is invalid or malformed
            return null;
        }
    }

    public static boolean isSameDomain(String url, String domain) {
        String linkDomain = getDomain(url);
        return linkDomain != null && linkDomain.equals(domain);
    }
}
