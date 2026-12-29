package com.minimix.instrument;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InstrumentTest {

    @Test
    void symbolIsNormalizedToUpperCase() {
        Instrument instrument = new Instrument("aapl", "Apple Inc.", InstrumentType.EQUITY, "usd");
        assertEquals("AAPL", instrument.getSymbol());
        assertEquals("USD", instrument.getCurrency());
    }

    @Test
    void blankSymbolIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Instrument(" ", "Apple Inc.", InstrumentType.EQUITY, "USD"));
    }

    @Test
    void invalidCurrencyIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Instrument("AAPL", "Apple Inc.", InstrumentType.EQUITY, "US"));
    }
}