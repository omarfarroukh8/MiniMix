package com.minimix.trade;

import com.minimix.instrument.InstrumentNotFoundException;
import com.minimix.instrument.InstrumentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    private final TradeRepository tradeRepository;
    private final InstrumentRepository instrumentRepository;

    public TradeController(TradeRepository tradeRepository,
                           InstrumentRepository instrumentRepository) {
        this.tradeRepository = tradeRepository;
        this.instrumentRepository = instrumentRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Trade book(@RequestBody CreateTradeRequest request) {
        String symbol = request.instrumentSymbol().trim().toUpperCase();
        instrumentRepository.findBySymbol(symbol)
                .orElseThrow(() -> new InstrumentNotFoundException(symbol));
        return tradeRepository.save(symbol, request.side(),
                request.quantity(), request.price(), request.tradeDate());
    }

    @GetMapping
    public List<Trade> listAll() {
        return tradeRepository.findAll();
    }
}