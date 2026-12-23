package com.pm.apigateway.filter;

import io.opentelemetry.api.trace.Span;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
public class TraceIdResponseFilter implements WebFilter {

  @Override
  public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
    Span span = Span.current();
    String traceId = span.getSpanContext().isValid()
        ? span.getSpanContext().getTraceId()
        : null;
    if (traceId != null) {
      exchange.getResponse().getHeaders().add("X-Trace-Id", traceId);
    }
    return chain.filter(exchange);
  }
}
