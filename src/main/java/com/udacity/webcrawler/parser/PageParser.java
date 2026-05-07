package com.udacity.webcrawler.parser;

import java.util.List;
import java.util.Map;

public interface PageParser {
  Result parse();

  record Result(Map<String, Integer> wordCounts, List<String> links) {}
}
