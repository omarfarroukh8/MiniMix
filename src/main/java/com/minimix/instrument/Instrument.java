package com.minimix.instrument;

import java.util.Objects;

public final class Instrument {

    private final String symbol;
    private final String name;
    private final InstrumentType type;
    private final String currency;

    public Instrument(String symbol, String name, InstrumentType type, String currency) {
        this.symbol = normalizeSymbol(symbol);
        this.name = requireText(name, "name");
        this.type = Objects.requireNonNull(type, "type is required");
        this.currency = normalizeCurrency(currency);
    }

    private static String normalizeSymbol(String symbol) {
        return requireText(symbol, "symbol").toUpperCase();
    }

    private static String normalizeCurrency(String currency) {
        String value = requireText(currency, "currency").toUpperCase();
        if (value.length() != 3) {
            throw new IllegalArgumentException("currency must be a 3-letter ISO code");
        }
        return value;
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required");
        }
        return value.trim();
    }

    public String getSymbol() { return symbol; }
    public String getName() { return name; }
    public InstrumentType getType() { return type; }
    public String getCurrency() { return currency; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Instrument other)) return false;
        return symbol.equals(other.symbol);
    }

    @Override
    public int hashCode() {
        return symbol.hashCode();
    }

    @Override
    public String toString() {
        return symbol + " (" + type + ", " + currency + ")";
    }
}