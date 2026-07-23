package com.fx.api.service;

import java.util.concurrent.atomic.AtomicBoolean;

import org.springframework.stereotype.Component;

/** Runtime operational switch; it intentionally resets to accepting after a restart. */
@Component
public class AcceptingState {

    private final AtomicBoolean accepting = new AtomicBoolean(true);

    public boolean isAccepting() {
        return accepting.get();
    }

    public boolean set(boolean value) {
        accepting.set(value);
        return value;
    }
}
