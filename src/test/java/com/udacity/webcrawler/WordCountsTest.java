package com.udacity.webcrawler;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Map;
import org.junit.jupiter.api.Test;

class WordCountsTest {
  @Test void sorts() {
    Map<String,Integer> out = WordCounts.sort(Map.of("aa",2,"bbbb",2,"c",10),2);
    assertEquals(2, out.size());
    assertTrue(out.containsKey("c"));
  }
}
