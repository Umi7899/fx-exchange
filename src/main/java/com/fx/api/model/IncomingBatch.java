package com.fx.api.model;

import java.time.Instant;
import java.util.List;

/** Batch received from fx-orchestrator. Field names mirror its JSON contract. */
public record IncomingBatch(long batchId, Instant generatedAt, List<IncomingRate> rates) {}
