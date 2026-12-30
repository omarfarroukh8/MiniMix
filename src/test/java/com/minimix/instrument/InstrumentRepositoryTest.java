package com.minimix.instrument;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InstrumentRepositoryTest {

    @Test
    void findsInstrumentByLowerCaseSymbol() {
        InstrumentRepository repository = new InstrumentRepository();
        repository.register(new Instrument("AAPL", "Apple Inc.", InstrumentType.EQUITY, "USD"));

        assertTrue(repository.findBySymbol("aapl").isPresent());
        assertEquals("Apple Inc.", repository.findBySymbol("aapl").get().getName());
    }

    @Test
    void duplicateSymbolIsRejected() {
        InstrumentRepository repository = new InstrumentRepository();
        repository.register(new Instrument("AAPL", "Apple Inc.", InstrumentType.EQUITY, "USD"));

        assertThrows(IllegalStateException.class,
                () -> repository.register(new Instrument("aapl", "Apple Duplicate", InstrumentType.EQUITY, "USD")));
    }

    @Test
    void findAllReturnsInstrumentsSortedBySymbol() {
        InstrumentRepository repository = new InstrumentRepository();
        repository.register(new Instrument("MSFT", "Microsoft", InstrumentType.EQUITY, "USD"));
        repository.register(new Instrument("AAPL", "Apple Inc.", InstrumentType.EQUITY, "USD"));

        assertEquals("AAPL", repository.findAll().get(0).getSymbol());
        assertEquals("MSFT", repository.findAll().get(1).getSymbol());
    }
}