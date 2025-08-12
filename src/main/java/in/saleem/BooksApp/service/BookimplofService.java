package in.saleem.BooksApp.service;

import in.saleem.BooksApp.beans.Book;
import in.saleem.BooksApp.dao.BookDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

@Service
public class BookimplofService implements BookService{

    @Autowired
    private BookDao bookDao;

    @Override
    public void bookProcess() {
      String filePath = "C:\\Users\\falcon\\Downloads\\SPRINGBOOT\\BooksApp\\book.txt";

      try {

       Stream<String> lines = Files.lines(Paths.get(filePath));

       lines.forEach(line -> {
           String[] values = line.split(",");
           String id = values[0];
           String name = values[1];
           String price = values[2];

           Book b = new Book();
           b.setBookId(Integer.parseInt(id));
           b.setBookName(name);
           b.setBookPrice(Double.parseDouble(price));

        int cnt = bookDao.insertBook(b);
        if (cnt >0) {
            System.out.println("Record inserted..");
        }

       });

      } catch (Exception e) {
      e.printStackTrace();
      }


    }
}
