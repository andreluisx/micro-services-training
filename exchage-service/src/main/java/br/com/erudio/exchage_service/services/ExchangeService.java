package br.com.erudio.exchage_service.services;

import br.com.erudio.exchage_service.model.Exchange;
import br.com.erudio.exchage_service.repositorys.ExchangeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ExchangeService {

    @Autowired
    private ExchangeRepository exchangeRepository;

    public Exchange createExchange(BigDecimal amount, String from, String to){
        Exchange exchange = new Exchange();
        exchange.setConversionFactor(amount);
        exchange.setFrom(from);
        exchange.setTo(to);
        return exchangeRepository.save(exchange);
    }

    public Exchange findByFromAndTo(String from, String to){
        return exchangeRepository.findByFromAndTo(from, to);
    }
}
