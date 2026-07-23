package com.fx.api.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class OrchestratorClient {

    private static final Logger log = LoggerFactory.getLogger(OrchestratorClient.class);

    private final RestTemplate http;
    private final String baseUrl;

    public OrchestratorClient(RestTemplate http,
                              @Value("${fx.orchestrator.url}") String baseUrl) {
        this.http = http;
        this.baseUrl = trimSlash(baseUrl);
    }

    /** A callback failure is logged but never breaks the feed request we are serving. */
    public void ack(long batchId, String status) {
        try {
            http.postForEntity(baseUrl + "/api/feed/ack", new AckMessage(batchId, status), Void.class);
        } catch (RestClientException e) {
            log.warn("Could not ACK batch #{} to {}: {}", batchId, baseUrl, rootCause(e));
        }
    }

    private record AckMessage(long batchId, String status) {}

    private static String trimSlash(String url) {
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }

    private static String rootCause(Throwable t) {
        Throwable cause = t;
        while (cause.getCause() != null && cause.getCause() != cause) {
            cause = cause.getCause();
        }
        return cause.getClass().getSimpleName() + ": " + cause.getMessage();
    }
}
