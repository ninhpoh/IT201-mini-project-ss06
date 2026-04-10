package re.book.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import re.book.model.Book;
import re.book.repository.BookRespository;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRespository  bookRespository;

    public BookService(BookRespository bookRespository) {
        this.bookRespository = bookRespository;
    }

    public List<Book> findAll() {
        return bookRespository.getBooks();
    }
}
