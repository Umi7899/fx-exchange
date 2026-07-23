package com.fx.api.web;

import com.fx.api.service.AcceptingState;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AcceptingController {

    private final AcceptingState accepting;

    public AcceptingController(AcceptingState accepting) {
        this.accepting = accepting;
    }

    @GetMapping("/accepting")
    public Map<String, Boolean> getAccepting() {
        return Map.of("accepting", accepting.isAccepting());
    }

    @PostMapping("/accepting")
    public Map<String, Boolean> setAccepting(@RequestBody AcceptingRequest request) {
        return Map.of("accepting", accepting.set(request.accepting()));
    }

    public record AcceptingRequest(boolean accepting) {}
}
