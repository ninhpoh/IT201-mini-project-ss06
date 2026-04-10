package re.book.repository;

import org.springframework.stereotype.Repository;
import re.book.model.Book;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRespository {
    List<Book> books;

    public List<Book> getBooks() {
        return books;
    }

    public BookRespository () {
        books = new ArrayList<>();
        books.add( new Book(1,"sang a", "tran an nikn",100));
        books.add( new Book(2,"sang b", "tran an nikn",100));
        books.add( new Book(3,"sang c", "tran an nikn",100));
        books.add( new Book(4,"sang d", "tran an nikn",100));
        books.add( new Book(5,"sang f", "tran an nikn",100));
    }
}
