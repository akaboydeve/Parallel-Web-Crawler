package com.udacity.webcrawler.profiler;

import java.io.*;
import java.lang.reflect.Proxy;
import java.nio.file.*;
import java.time.Clock;

public final class ProfilerImpl implements Profiler {
  private final Clock clock;
  private final ProfilingState state = new ProfilingState();

  public ProfilerImpl(Clock clock) { this.clock = clock; }

  @Override
  public <T> T wrap(Class<T> klass, T delegate) {
    Object proxy = Proxy.newProxyInstance(klass.getClassLoader(), new Class<?>[] {klass}, new ProfilingMethodInterceptor(delegate, clock, state));
    return klass.cast(proxy);
  }

  @Override
  public void writeData(Path path) throws IOException {
    try (Writer writer = Files.newBufferedWriter(path)) {
      writer.write("Run at " + state.getStart() + System.lineSeparator());
      for (var e : state.snapshot().entrySet()) {
        long ms = e.getValue().toMillis();
        writer.write(e.getKey() + " took 0m " + (ms / 1000) + "s " + (ms % 1000) + "ms" + System.lineSeparator());
      }
    }
  }
}
