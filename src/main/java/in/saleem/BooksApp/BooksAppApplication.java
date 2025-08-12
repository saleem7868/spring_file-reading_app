package in.saleem.BooksApp;

import in.saleem.BooksApp.service.BookService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class BooksAppApplication {

	public static void main(String[] args) {

        ConfigurableApplicationContext bookService = SpringApplication.run(BooksAppApplication.class, args);

        BookService bookService1 = bookService.getBean(BookService.class);
        bookService1.bookProcess();
    }

}
