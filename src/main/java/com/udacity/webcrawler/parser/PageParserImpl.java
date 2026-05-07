package com.udacity.webcrawler.parser;

import java.io.IOException;
import java.util.*;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public class PageParserImpl implements PageParser {
  private final String url;

  public PageParserImpl(String url) { this.url = url; }

  @Override
  public Result parse() {
    try {
      Document doc = Jsoup.connect(url).get();
      String text = doc.body() == null ? "" : doc.body().text().toLowerCase(Locale.ROOT);
      Map<String, Integer> counts = new HashMap<>();
      for (String w : text.split("[^a-zA-Z0-9]+")) if (!w.isBlank()) counts.merge(w, 1, Integer::sum);
      List<String> links = doc.select("a[href]").stream().map(e -> e.absUrl("href")).filter(s -> !s.isBlank()).toList();
      return new Result(counts, links);
    } catch (IOException e) {
      return new Result(Map.of(), List.of());
    }
  }
}
