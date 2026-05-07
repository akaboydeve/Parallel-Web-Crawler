package com.udacity.webcrawler;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public final class WordCounts {
  private WordCounts() {}

  public static final Comparator<Map.Entry<String, Integer>> COMPARATOR =
      Comparator.<Map.Entry<String, Integer>, Integer>comparing(Map.Entry::getValue).reversed()
          .thenComparing(e -> e.getKey().length(), Comparator.reverseOrder())
          .thenComparing(Map.Entry::getKey);

  public static Map<String, Integer> sort(Map<String, Integer> wordCounts, int popularWordCount) {
    return wordCounts.entrySet().stream()
        .sorted(COMPARATOR)
        .limit(popularWordCount)
        .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (a, b) -> a, LinkedHashMap::new));
  }
}
