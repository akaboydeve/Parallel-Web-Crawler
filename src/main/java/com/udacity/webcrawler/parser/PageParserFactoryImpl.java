package com.udacity.webcrawler.parser;

public class PageParserFactoryImpl implements PageParserFactory {
  @Override public PageParser get(String url) { return new PageParserImpl(url); }
}
