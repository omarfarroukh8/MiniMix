package com.minimix.instrument;

public record CreateInstrumentRequest(
        String symbol,
        String name,
        InstrumentType type,
        String currency
        ) {

}

