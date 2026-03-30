package br.com.erudio.book_service.services;

import br.com.erudio.book_service.dto.Exchange;
import br.com.erudio.book_service.models.Book;
import br.com.erudio.book_service.proxy.ExchangeProxy;
import br.com.erudio.book_service.repositorys.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private ExchangeProxy proxy;

    public Book findOneById(Long id, String currency) {

        Book book = bookRepository.findById(id).orElseThrow();

        Exchange exchange = proxy.getExchange(book.getPrice(), "USD", currency);
        assert exchange != null;
        book.setPrice(exchange.getConvertedValue());

        return book;
    }

//    public Book findOneById(Long id, String currency) {
//
//        Book book = bookRepository.findById(id).orElseThrow();
//
//        HashMap<String, String> params = new HashMap<>();
//
//        params.put("amount", book.getPrice().toString());
//        params.put("from", "USD");
//        params.put("to", currency);
//
//        var response = new RestTemplate().getForEntity("http://localhost:8000/exchange-service/{amount}/{from}/{to}", Exchange.class, params);
//
//        Exchange exchange = response.getBody();
//        assert exchange != null;
//        book.setPrice(exchange.getConvertedValue());
//
//
//        return book;
//    }
}
