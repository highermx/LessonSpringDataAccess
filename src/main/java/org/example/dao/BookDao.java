package org.example.dao;

import org.example.model.Book;
import java.util.List;
import java.util.Optional;

public interface BookDao {
    void save(Book book);
    Optional<Book> findById(Long id);
    List<Book> findByAuthorId(Long authorId);
    void update(Book book);
    void delete(Long id);
}
