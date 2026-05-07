package com.udacity.webcrawler.json;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.udacity.webcrawler.CrawlResult;
import java.io.*;
import java.nio.file.*;

public final class CrawlResultWriter {
  private final CrawlResult result;
  public CrawlResultWriter(CrawlResult result){this.result=result;}
  public void write(Path path) throws IOException { try (Writer w = Files.newBufferedWriter(path)) { write(w);} }
  public void write(Writer writer) throws IOException { new ObjectMapper().disable(JsonGenerator.Feature.AUTO_CLOSE_TARGET).writeValue(writer, result); }
}
