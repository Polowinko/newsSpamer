package org.polowinko.newsspamer.model;

public class NewsItem {
    public NewsItem(String title, String description, String url, String source) {
        this.title = title;
        this.description = description;
        this.url = url;
        this.source = source;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getUrl() {
        return url;
    }

    public String getSource() {
        return source;
    }

    private final String title;
    private final String description;
    private final String url;
    private final String source;
}
