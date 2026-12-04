package guru.springframework.spring_webapp.bootstrap;

import guru.springframework.spring_webapp.domain.Author;
import guru.springframework.spring_webapp.domain.Book;
import guru.springframework.spring_webapp.domain.Publisher;
import guru.springframework.spring_webapp.repository.AuthorRepository;
import guru.springframework.spring_webapp.repository.BookRepository;
import guru.springframework.spring_webapp.repository.PublisherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootsrapData implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final PublisherRepository publisherRepository;

    public BootsrapData(AuthorRepository authorRepository, BookRepository bookRepository, PublisherRepository publisherRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
        this.publisherRepository = publisherRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Author nick = new Author();
        nick.setFirstName("Nick");
        nick.setLastName("Baggins");

        Book tfl = new Book();
        tfl.setTitle("The furry logic");
        tfl.setIsbn("347587");

        Author nickSaved = authorRepository.save(nick);
        Book tflSaved = bookRepository.save(tfl);

        Author rusko = new Author();
        rusko.setFirstName("Rusko");
        rusko.setLastName("Ohana");

        Book echo = new Book();
        echo.setTitle("Echo");
        echo.setIsbn("239637");

        Author ruskoSaved = authorRepository.save(rusko);
        Book echoSaved = bookRepository.save(echo);

        nickSaved.getBooks().add(tflSaved);
        ruskoSaved.getBooks().add(echoSaved);
        tflSaved.getAuthors().add(nickSaved);
        echoSaved.getAuthors().add(ruskoSaved);

        Publisher publisher = new Publisher();
        publisher.setPublisherName("My Publisher");
        publisher.setAddress("123 Main");
        Publisher savedPublisher = publisherRepository.save(publisher);

        tfl.setPublisher(savedPublisher);
        echo.setPublisher(savedPublisher);

        authorRepository.save(nickSaved);
        authorRepository.save(ruskoSaved);
        bookRepository.save(tflSaved);
        bookRepository.save(echoSaved);

        System.out.println("In bootstrap");
        System.out.println("Author count: " + authorRepository.count());
        System.out.println("Book count: " + bookRepository.count());

        System.out.println("Publisher Count: " + publisherRepository.count());
    }
}