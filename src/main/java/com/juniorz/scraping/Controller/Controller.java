package com.juniorz.scraping.Controller;

import com.juniorz.scraping.Service.ScrapingService;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.jsoup.nodes.Element;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
public class Controller {

    private final ScrapingService scrapingService;

    public Controller(ScrapingService scrapingService) {
        this.scrapingService = scrapingService;
    }

    @GetMapping("/scrapeAndSaveBooks")
    public String scrapeAndSaveBooks(@RequestParam String url) {
        try {
            Document doc = scrapingService.bringHtml(url);

            // Fetching all books
            Elements bookElements = doc.select("article.product_pod");
            List<Map<String, String>> books = new ArrayList<>();

            for (Element book : bookElements) {
                Map<String, String> data = new HashMap<>();
                data.put("title", book.select("h3 a").attr("title"));
                data.put("price", book.select(".price_color").text());
                data.put("rating", book.select("p.star-rating").attr("class").replace("star-rating", "").trim());
                books.add(data);
            }

            // save to CSV
            String fileName = "books.csv";
            FileWriter csvWriter = new FileWriter(fileName);
            csvWriter.append("title     ,price,     rating\n");
            for (Map<String, String> book : books) {
                csvWriter.append(book.get("title")).append(",   ");
                csvWriter.append(book.get("price")).append(",   ");
                csvWriter.append(book.get("rating")).append(",  ").append("\n");
            }
            csvWriter.flush();
            csvWriter.close();

            return "Saved to CSV: " + fileName;

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
