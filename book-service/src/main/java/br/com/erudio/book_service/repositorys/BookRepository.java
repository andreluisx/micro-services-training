package br.com.erudio.book_service.repositorys;

import br.com.erudio.book_service.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
