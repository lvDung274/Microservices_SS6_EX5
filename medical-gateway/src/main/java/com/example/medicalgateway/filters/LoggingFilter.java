package com.example.medicalgateway.filters;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.net.InetAddress;
import java.net.InetSocketAddress;

@Slf4j
@Component
public class LoggingFilter implements GlobalFilter, Ordered {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        long startTime = System.currentTimeMillis();
        ServerHttpRequest request = exchange.getRequest();

        String clientIp = resolveClientIp(request);
        String method = request.getMethod() != null ? request.getMethod().name() : "UNKNOWN";
        String path = request.getURI().getRawPath();

        log.info(">>> [PRE-FILTER] Incoming request | IP: {} | Method: {} | Path: {} | URI: {} | Headers: {}",
                clientIp,
                method,
                path,
                request.getURI(),
                request.getHeaders());

        return chain.filter(exchange)
                .doOnError(throwable -> {
                    long duration = System.currentTimeMillis() - startTime;
                    log.error("!!! [ERROR-FILTER] Request failed | IP: {} | Method: {} | Path: {} | Error: {} | Time: {}ms",
                            clientIp,
                            method,
                            path,
                            throwable.getMessage(),
                            duration);
                })
                .doFinally(signalType -> {
                    long duration = System.currentTimeMillis() - startTime;
                    ServerHttpResponse response = exchange.getResponse();

                    log.info("<<<< [POST-FILTER] Outgoing response | IP: {} | Method: {} | Path: {} | Status: {} | Time: {}ms",
                            clientIp,
                            method,
                            path,
                            response.getStatusCode(),
                            duration);
                });
    }
    private String resolveClientIp(ServerHttpRequest request) {
        String forwardedFor = request.getHeaders().getFirst("X-Forwarded-For");
        if (forwardedFor != null && !forwardedFor.isBlank()) {
            return forwardedFor.split(",")[0].trim();
        }

        InetSocketAddress remoteAddress = request.getRemoteAddress();
        if (remoteAddress != null) {
            InetAddress address = remoteAddress.getAddress();
            if (address != null) {
                return address.getHostAddress();
            }
            return remoteAddress.getHostString();
        }

        return "UNKNOWN";
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
