package com.udacity.webcrawler;

import static org.junit.jupiter.api.Assertions.*;

import com.udacity.webcrawler.json.ConfigurationLoader;
import com.udacity.webcrawler.json.CrawlerConfiguration;
import java.io.StringReader;
import org.junit.jupiter.api.Test;

class ConfigurationLoaderTest {
  @Test
  void parsesJson() throws Exception {
    String json = "{" +
        "\"startPages\":[\"https://example.com\"]," +
        "\"parallelism\":4," +
        "\"maxDepth\":2," +
        "\"timeoutSeconds\":7," +
        "\"popularWordCount\":3" +
        "}";
    CrawlerConfiguration config = ConfigurationLoader.read(new StringReader(json));
    assertEquals(1, config.getStartPages().size());
    assertEquals(4, config.getParallelism());
  }
}
