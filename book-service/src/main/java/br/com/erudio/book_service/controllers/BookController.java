package br.com.erudio.book_service.controllers;

import br.com.erudio.book_service.models.Book;
import br.com.erudio.book_service.repositorys.BookRepository;
import br.com.erudio.book_service.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/book-service")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/{id}/{currency}")
    Book getBook(
            @PathVariable("id")
            Long id,
            @PathVariable("currency")
            String currency){

        return bookService.findOneById(id, currency);

    }

}
