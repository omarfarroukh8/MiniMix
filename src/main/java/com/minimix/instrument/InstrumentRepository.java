package com.minimix.instrument;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InstrumentRepository {

    private final Map<String, Instrument> instruments = new ConcurrentHashMap<>();

    public void register(Instrument instrument) {
        Instrument existing = instruments.putIfAbsent(instrument.getSymbol(), instrument);
        if (existing != null) {
            throw new IllegalArgumentException("instrument already registered: " + instrument.getSymbol());
        }
    }

    public Optional<Instrument> findBySymbol(String symbol) {
        if (symbol == null || symbol.isBlank()) {
            return Optional.empty();
        }
        return Optional.ofNullable(instruments.get(symbol.trim().toUpperCase()));
    }

    public List<Instrument> findAll() {
        List<Instrument> result = new ArrayList<>(instruments.values());
        result.sort(Comparator.comparing(Instrument::getSymbol));
        return result;
    }
}