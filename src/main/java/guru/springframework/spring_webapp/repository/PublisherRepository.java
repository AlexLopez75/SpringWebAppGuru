package guru.springframework.spring_webapp.repository;

import guru.springframework.spring_webapp.domain.Publisher;
import org.springframework.data.repository.CrudRepository;

public interface PublisherRepository extends CrudRepository<Publisher, Long> {
}