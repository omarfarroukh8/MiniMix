package com.minimix.trade;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateTradeRequest(
        String instrumentSymbol,
        TradeSide side,
        BigDecimal quantity,
        BigDecimal price,
        LocalDate tradeDate
) {
}