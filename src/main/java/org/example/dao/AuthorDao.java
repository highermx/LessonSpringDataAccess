package org.example.dao;

import org.example.model.Author;
import java.util.List;
import java.util.Optional;

public interface AuthorDao {
    void save(Author author);
    Optional<Author> findById(Long id);
    List<Author> findAll();
    void update(Author author);
    void delete(Long id);
}
