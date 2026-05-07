package com.udacity.webcrawler;

import java.util.Map;

public record CrawlResult(Map<String, Integer> wordCounts, int urlsVisited) {}
