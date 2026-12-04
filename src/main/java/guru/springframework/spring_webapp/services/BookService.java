package guru.springframework.spring_webapp.services;

import guru.springframework.spring_webapp.domain.Book;

public interface BookService {
    Iterable<Book> findAll();
}
