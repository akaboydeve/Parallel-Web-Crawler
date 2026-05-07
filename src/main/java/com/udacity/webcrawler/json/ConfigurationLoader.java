package com.udacity.webcrawler.json;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.*;
import java.nio.file.*;

public final class ConfigurationLoader {
  private final Path path;
  public ConfigurationLoader(Path path){this.path=path;}
  public static CrawlerConfiguration read(Reader reader) throws IOException {
    return new ObjectMapper().disable(JsonParser.Feature.AUTO_CLOSE_SOURCE).readValue(reader, CrawlerConfiguration.class);
  }
  public CrawlerConfiguration load() throws IOException {
    try (Reader r = Files.newBufferedReader(path)) { return read(r); }
  }
}
