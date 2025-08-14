package com.juniorz.scraping.Controller;

import java.util.Map;

public class ScrapRequest {
    private String url;
    private Map<String, String> selectors;

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Map<String, String> getSelectors() {
        return selectors;
    }

    public void setSelectors(Map<String, String> selectors) {
        this.selectors = selectors;
    }
}
