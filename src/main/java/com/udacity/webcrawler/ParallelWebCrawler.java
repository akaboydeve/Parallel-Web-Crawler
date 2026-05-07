package com.udacity.webcrawler;

import com.udacity.webcrawler.parser.PageParser;
import com.udacity.webcrawler.parser.PageParserFactory;
import java.util.*;
import java.util.concurrent.*;

public class ParallelWebCrawler implements WebCrawler {
  private final PageParserFactory parserFactory; private final int maxDepth,popularWordCount; private final ForkJoinPool pool;
  public ParallelWebCrawler(PageParserFactory parserFactory,int parallelism,int maxDepth,int popularWordCount){this.parserFactory=parserFactory;this.maxDepth=maxDepth;this.popularWordCount=popularWordCount;this.pool=new ForkJoinPool(Math.max(2,parallelism));}
  @Override public CrawlResult crawl(List<String> startingUrls){Set<String> visited=ConcurrentHashMap.newKeySet(); ConcurrentMap<String,Integer> counts=new ConcurrentHashMap<>(); List<RecursiveAction> tasks=startingUrls.stream().map(u->new Task(u,maxDepth,visited,counts)).toList(); pool.invoke(new RecursiveAction(){@Override protected void compute(){invokeAll(tasks);}}); return new CrawlResult(WordCounts.sort(counts,popularWordCount),visited.size());}
  private class Task extends RecursiveAction{ private final String url; private final int depth; private final Set<String> visited; private final ConcurrentMap<String,Integer> counts; Task(String url,int depth,Set<String> visited,ConcurrentMap<String,Integer> counts){this.url=url;this.depth=depth;this.visited=visited;this.counts=counts;} @Override protected void compute(){ if(depth<=0||!visited.add(url))return; PageParser.Result r=parserFactory.get(url).parse(); r.wordCounts().forEach((k,v)->counts.merge(k,v,Integer::sum)); invokeAll(r.links().stream().map(l->new Task(l,depth-1,visited,counts)).toList()); }}
}
