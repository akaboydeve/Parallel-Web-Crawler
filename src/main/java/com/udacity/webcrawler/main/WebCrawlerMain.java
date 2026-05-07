package com.udacity.webcrawler.main;

import com.udacity.webcrawler.*;
import com.udacity.webcrawler.json.*;
import com.udacity.webcrawler.parser.PageParserFactoryImpl;
import com.udacity.webcrawler.profiler.*;
import java.io.OutputStreamWriter;
import java.nio.file.Path;
import java.time.Clock;

public final class WebCrawlerMain {
  public static void main(String[] args) throws Exception {
    if (args.length != 1) {
      throw new IllegalArgumentException("Usage: WebCrawlerMain <config.json>");
    }

    CrawlerConfiguration config = new ConfigurationLoader(Path.of(args[0])).load();
    WebCrawler implementation =
        config.getParallelism() <= 1
            ? new SequentialWebCrawler(new PageParserFactoryImpl(), config.getMaxDepth(), config.getPopularWordCount())
            : new ParallelWebCrawler(new PageParserFactoryImpl(), config.getParallelism(), config.getMaxDepth(), config.getPopularWordCount());

    Profiler profiler = new ProfilerImpl(Clock.systemUTC());
    WebCrawler crawler = profiler.wrap(WebCrawler.class, implementation);

    CrawlResult result = crawler.crawl(config.getStartPages());
    CrawlResultWriter writer = new CrawlResultWriter(result);
    if (config.getResultPath().isBlank()) {
      writer.write(new OutputStreamWriter(System.out));
    } else {
      writer.write(Path.of(config.getResultPath()));
    }

    if (!config.getProfileOutputPath().isBlank()) {
      profiler.writeData(Path.of(config.getProfileOutputPath()));
    }
  }
}
