package guru.springframework.spring_webapp.repository;

import guru.springframework.spring_webapp.domain.Book;
import org.springframework.data.repository.CrudRepository;

public interface BookRepository extends CrudRepository<Book, Long> {
}
