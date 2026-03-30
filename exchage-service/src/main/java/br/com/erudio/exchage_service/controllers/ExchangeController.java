package br.com.erudio.exchage_service.controllers;

import br.com.erudio.exchage_service.model.Exchange;
import br.com.erudio.exchage_service.services.ExchangeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/exchange-service")
public class ExchangeController {

    @Autowired
    private ExchangeService exchangeService;

    // localhost:8000/exchange-service/5/USD/BRL
    @PostMapping(value = "/{amount}/{from}/{to}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Exchange createExchange(
            @PathVariable("amount")
            BigDecimal amount,
            @PathVariable("from")
            String from,
            @PathVariable("to")
            String to
    ){
        return exchangeService.createExchange(amount, from, to);
    }

    // localhost:8000/exchange-service/5/USD/BRL
    @GetMapping(value = "/{amount}/{from}/{to}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Exchange getExchange(
            @PathVariable("amount")
            BigDecimal amount,
            @PathVariable("from")
            String from,
            @PathVariable("to")
            String to
    ){
        Exchange exchange = exchangeService.findByFromAndTo(from, to);

        if(exchange == null) throw new RuntimeException("Exchange not found");

        BigDecimal conversionFactor = exchange.getConversionFactor();
        BigDecimal convertedValue = conversionFactor.multiply(amount);
        exchange.setConvertedValue(convertedValue);
        exchange.setEnvironment("PORTA 8000");

        return exchange;
    }
}
