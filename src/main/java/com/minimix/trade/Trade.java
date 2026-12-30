package com.minimix.trade;
import java.math.BigDecimal;
import java.time.LocalDate;
public class Trade {
    private final long id;
    private final String instrumentSymbol;
    private final TradeSide side;
    private final BigDecimal quantity;
    private final BigDecimal price;
    private final LocalDate tradeDate;

    public Trade(long id, String instrumentSymbol, TradeSide side,
                 BigDecimal quantity, BigDecimal price, LocalDate tradeDate) {
        this.id = id;
        this.instrumentSymbol = instrumentSymbol;
        this.side = side;
        this.quantity = quantity;
        this.price = price;
        this.tradeDate = tradeDate;
    }

    public long getId() { return id; }
    public String getInstrumentSymbol() { return instrumentSymbol; }
    public TradeSide getSide() { return side; }
    public BigDecimal getQuantity() { return quantity; }
    public BigDecimal getPrice() { return price; }
    public LocalDate getTradeDate() { return tradeDate; }

    public BigDecimal getNotional() {
        return quantity.multiply(price);
    }
}
