package in.saleem.BooksApp.dao;

import in.saleem.BooksApp.beans.Book;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@Repository
public class BookImpl implements BookDao {

    @Value("${DD_URL}")
    private String DD_URL;

    @Value("${DD_UNAME}")
    private String DD_UNAME;

    @Value("${DD_PWD}")
    private String DD_PWD;

    @Value("${DD_DRIVER}")
    private String DD_DRIVER;

    @Override
    public int insertBook(Book book) {
        try {
            // 1️⃣ Load the MySQL JDBC driver into memory
            Class.forName(DD_DRIVER);

            // 2️⃣ Create a connection to the database using DriverManager
            try (Connection con = DriverManager.getConnection(DD_URL, DD_UNAME, DD_PWD)) {
                System.out.println("✅ Connection successful!");

                PreparedStatement pstmt = con.prepareStatement("INSERT INTO BOOKS VALUES(?,?,?)");
                pstmt.setInt(1, book.getBookId());
                pstmt.setString(2, book.getBookName());
                pstmt.setDouble(3, book.getBookPrice());

                return pstmt.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
