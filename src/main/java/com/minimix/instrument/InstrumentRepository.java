package com.minimix.instrument;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InstrumentRepository {

    private final Map<String, Instrument> instrumentsBySymbol = new ConcurrentHashMap<>();

    public void register(Instrument instrument) {
        Instrument existing = instrumentsBySymbol.putIfAbsent(instrument.getSymbol(), instrument);
        if (existing != null) {
            throw new IllegalStateException("instrument already registered: " + instrument.getSymbol());
        }

    }

    public Optional<Instrument> findBySymbol(String symbol) {
        if (symbol == null || symbol.isBlank()) {
            return Optional.empty();
        }
        return Optional.ofNullable(instrumentsBySymbol.get(symbol.trim().toUpperCase()));
    }

    public List<Instrument> findAll() {
        return instrumentsBySymbol.values().stream()
                .sorted(Comparator.comparing(Instrument::getSymbol))
                .toList();
    }
}