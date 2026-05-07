package com.udacity.webcrawler.profiler;

import java.lang.reflect.*;
import java.time.*;

final class ProfilingMethodInterceptor implements InvocationHandler {
  private final Object delegate;
  private final Clock clock;
  private final ProfilingState state;

  ProfilingMethodInterceptor(Object delegate, Clock clock, ProfilingState state) {
    this.delegate = delegate;
    this.clock = clock;
    this.state = state;
  }

  @Override
  public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
    if (method.getDeclaringClass().equals(Object.class) && method.getName().equals("equals")) {
      return proxy == args[0];
    }

    Instant start = Instant.now(clock);
    try {
      return method.invoke(delegate, args);
    } catch (InvocationTargetException e) {
      throw e.getCause();
    } catch (IllegalAccessException e) {
      throw new RuntimeException(e);
    } finally {
      if (method.isAnnotationPresent(Profiled.class)) {
        state.record(method.getDeclaringClass(), method.getName(), Duration.between(start, Instant.now(clock)));
      }
    }
  }
}
