package com.minimix.instrument;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instruments")
public class InstrumentController {

    private final InstrumentRepository repository;

    public InstrumentController(InstrumentRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Instrument> listAll() {
        return repository.findAll();
    }
    @GetMapping("/{symbol}")
    public Instrument getBySymbol(@PathVariable String symbol) {
        return repository.findBySymbol(symbol)
                .orElseThrow(() -> new InstrumentNotFoundException(symbol));
    }

    @PostMapping
    public Instrument create(@RequestBody CreateInstrumentRequest request) {
        Instrument instrument = new Instrument(
                request.symbol(),
                request.name(),
                request.type(),
                request.currency()

        );
        repository.register(instrument);
        return instrument;
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleConflict(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    }
    @ExceptionHandler(InstrumentNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String handleNotFound(InstrumentNotFoundException ex) {
        return ex.getMessage();
    }
}

