package com.minimix.instrument;
public class InstrumentNotFoundException extends RuntimeException {
    public InstrumentNotFoundException(String symbol) {
        super("instrument not found: " + symbol);
    }
}