package library.Repository;

import library.Model.Book;
import java.util.List;

public interface BookRepository {
    List<Book> searchByTitle(String title);
}