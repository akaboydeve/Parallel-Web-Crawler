package com.udacity.webcrawler.profiler;

import java.time.Duration;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class ProfilingState {
  private final Instant start = Instant.now();
  private final Map<String, Duration> elapsed = new ConcurrentHashMap<>();

  public void record(Class<?> clazz, String method, Duration duration) {
    String key = clazz.getName() + "#" + method;
    elapsed.merge(key, duration, Duration::plus);
  }

  public Instant getStart() { return start; }

  public Map<String, Duration> snapshot() { return new TreeMap<>(elapsed); }
}
