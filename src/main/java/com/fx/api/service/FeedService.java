package com.fx.api.service;

import com.fx.api.model.IncomingBatch;
import com.fx.api.model.IncomingRate;
import com.fx.api.repo.RateRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FeedService {

    private static final Logger log = LoggerFactory.getLogger(FeedService.class);

    private final RateRepository rates;
    private final AcceptingState accepting;
    private final OrchestratorClient orchestrator;

    public FeedService(RateRepository rates,
                       AcceptingState accepting,
                       OrchestratorClient orchestrator) {
        this.rates = rates;
        this.accepting = accepting;
        this.orchestrator = orchestrator;
    }

    public void handle(IncomingBatch batch) {
        if (!accepting.isAccepting()) {
            log.info("Declined batch #{} because ACCEPTING is OFF", batch.batchId());
            orchestrator.ack(batch.batchId(), "DECLINED");
            return;
        }

        int stored = 0;
        for (IncomingRate rate : batch.rates()) {
            stored += rates.insert(rate.base(), rate.quote(), rate.rate());
        }
        log.info("Stored {} rates from batch #{}", stored, batch.batchId());
        orchestrator.ack(batch.batchId(), "ACCEPTED");
    }
}
