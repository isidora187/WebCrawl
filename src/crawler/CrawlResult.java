package crawler;

public class CrawlResult {
    private final String url;
    private final boolean success;
    private final String errorMessage;

    public CrawlResult(String url, boolean success, String errorMessage) {
        this.url = url;
        this.success = success;
        this.errorMessage = errorMessage;
    }

    public String getUrl() {
        return url;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    @Override
    public String toString() {
        if (success) {
            return url + " - OK";
        } else {
            return url + " - ERROR: " + errorMessage;
        }
    }
}
