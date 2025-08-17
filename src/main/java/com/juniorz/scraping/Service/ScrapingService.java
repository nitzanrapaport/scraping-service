package com.juniorz.scraping.Service;

import org.jsoup.Jsoup;
import java.io.IOException;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
@Service
public class ScrapingService {
    /**
     * Fetches HTML content from the given URL and returns it as a Jsoup Document.
     *
     * @param url the URL to fetch HTML from
     * @return a Document object containing the parsed HTML
     * @throws IOException if an error occurs during the HTTP request
     */
    public Document bringHtml(String url) throws IOException {
        return Jsoup.connect(url).get();
    }

    /**
     * Extracts fields from the given Jsoup Document according to the provided selectors
     * and returns them as a field-content map.
     *
     * @param doc the Jsoup Document to extract content from
     * @param selectors mapping of fields to the relevant selectors in the HTML
     * @return a mapping of the fields to their extracted content
     */
    public Map<String, String> extractFields(Document doc, Map<String, String> selectors) {
        Map<String, String> results = new HashMap<>();
        for (Map.Entry<String, String> entry : selectors.entrySet()) {
            String value = doc.select(entry.getValue()).text();
            results.put(entry.getKey(), value);
        }
        return results;
    }
    /**
     * Receives a file name and a field-content map, and creates a CSV file with the map's data.
     *
     * @param data a mapping of the fields to their extracted content
     * @param fileName the file to write to
     * @throws IOException if an error occurs while writing the file
     */
    public void saveContentToCsv(Map<String, String> data, String fileName) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println(String.join(",", data.keySet()));
            writer.println(String.join(",", data.values()));
        }
    }
}



