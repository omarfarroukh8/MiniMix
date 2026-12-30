package com.minimix.trade;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
@Repository
public class TradeRepository {
    private final Map<Long, Trade> trades = new LinkedHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);

    public Trade save(String instrumentSymbol, TradeSide side,
                      BigDecimal quantity, BigDecimal price, LocalDate tradeDate) {
        long id = sequence.getAndIncrement();
        Trade trade = new Trade(id, instrumentSymbol, side, quantity, price, tradeDate);
        trades.put(id, trade);
        return trade;
    }

    public List<Trade> findAll() {
        return new ArrayList<>(trades.values());
    }
}
