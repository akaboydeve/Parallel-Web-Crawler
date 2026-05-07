package com.udacity.webcrawler.json;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.*;

@JsonDeserialize(builder = CrawlerConfiguration.Builder.class)
public final class CrawlerConfiguration {
  private final List<String> startPages; private final List<String> ignoredUrls; private final List<String> ignoredWords;
  private final int parallelism, maxDepth, timeoutSeconds, popularWordCount; private final String implementationOverride, profileOutputPath, resultPath;
  private CrawlerConfiguration(Builder b){startPages=List.copyOf(b.startPages);ignoredUrls=List.copyOf(b.ignoredUrls);ignoredWords=List.copyOf(b.ignoredWords);parallelism=b.parallelism;implementationOverride=b.implementationOverride;maxDepth=b.maxDepth;timeoutSeconds=b.timeoutSeconds;popularWordCount=b.popularWordCount;profileOutputPath=b.profileOutputPath;resultPath=b.resultPath;}
  public List<String> getStartPages(){return startPages;} public List<String> getIgnoredUrls(){return ignoredUrls;} public List<String> getIgnoredWords(){return ignoredWords;} public int getParallelism(){return parallelism;} public String getImplementationOverride(){return implementationOverride;} public int getMaxDepth(){return maxDepth;} public int getTimeoutSeconds(){return timeoutSeconds;} public int getPopularWordCount(){return popularWordCount;} public String getProfileOutputPath(){return profileOutputPath;} public String getResultPath(){return resultPath;}
  public static final class Builder { private final List<String> startPages=new ArrayList<>(), ignoredUrls=new ArrayList<>(), ignoredWords=new ArrayList<>(); private int parallelism=1,maxDepth=1,timeoutSeconds=5,popularWordCount=3; private String implementationOverride="",profileOutputPath="",resultPath="";
    @JsonProperty("startPages") public Builder addStartPages(List<String> v){if(v!=null)startPages.addAll(v);return this;}
    @JsonProperty("ignoredUrls") public Builder addIgnoredUrls(List<String> v){if(v!=null)ignoredUrls.addAll(v);return this;}
    @JsonProperty("ignoredWords") public Builder addIgnoredWords(List<String> v){if(v!=null)ignoredWords.addAll(v);return this;}
    @JsonProperty("parallelism") public Builder setParallelism(int v){parallelism=v;return this;}
    @JsonProperty("implementationOverride") public Builder setImplementationOverride(String v){implementationOverride=v==null?"":v;return this;}
    @JsonProperty("maxDepth") public Builder setMaxDepth(int v){maxDepth=v;return this;}
    @JsonProperty("timeoutSeconds") public Builder setTimeoutSeconds(int v){timeoutSeconds=v;return this;}
    @JsonProperty("popularWordCount") public Builder setPopularWordCount(int v){popularWordCount=v;return this;}
    @JsonProperty("profileOutputPath") public Builder setProfileOutputPath(String v){profileOutputPath=v==null?"":v;return this;}
    @JsonProperty("resultPath") public Builder setResultPath(String v){resultPath=v==null?"":v;return this;}
    public CrawlerConfiguration build(){return new CrawlerConfiguration(this);} }
}
