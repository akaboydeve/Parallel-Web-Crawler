package com.udacity.webcrawler;

import com.udacity.webcrawler.parser.PageParser;
import com.udacity.webcrawler.parser.PageParserFactory;
import java.util.*;

public class SequentialWebCrawler implements WebCrawler {
  private final PageParserFactory parserFactory; private final int maxDepth; private final int popularWordCount;
  public SequentialWebCrawler(PageParserFactory parserFactory,int maxDepth,int popularWordCount){this.parserFactory=parserFactory;this.maxDepth=maxDepth;this.popularWordCount=popularWordCount;}
  @Override public CrawlResult crawl(List<String> startingUrls){Set<String> visited=new HashSet<>();Map<String,Integer> counts=new HashMap<>(); for(String u:startingUrls)crawlInternal(u,maxDepth,visited,counts); return new CrawlResult(WordCounts.sort(counts,popularWordCount),visited.size());}
  private void crawlInternal(String url,int depth,Set<String> visited,Map<String,Integer> counts){ if(depth<=0||!visited.add(url))return; PageParser.Result r=parserFactory.get(url).parse(); r.wordCounts().forEach((k,v)->counts.merge(k,v,Integer::sum)); for(String l:r.links()) crawlInternal(l,depth-1,visited,counts); }
}
