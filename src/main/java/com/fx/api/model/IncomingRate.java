package com.fx.api.model;

/** One rate in the upstream feed contract. */
public record IncomingRate(String base, String quote, double rate) {}
