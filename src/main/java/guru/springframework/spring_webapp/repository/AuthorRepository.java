package guru.springframework.spring_webapp.repository;

import guru.springframework.spring_webapp.domain.Author;
import org.springframework.data.repository.CrudRepository;

public interface AuthorRepository extends CrudRepository<Author, Long> {
}
