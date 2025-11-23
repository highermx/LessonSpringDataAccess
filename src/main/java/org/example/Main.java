package org.example;

import org.example.dao.AuthorDao;
import org.example.dao.BookDao;
import org.example.model.Author;
import org.example.model.Book;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext(DatabaseConfig.class)) {
            var authorDao = context.getBean(AuthorDao.class);
            var bookDao = context.getBean(BookDao.class);

            // Создание автора
            Author author = new Author();
            author.setName("Лев Толстой");
            author.setCountry("Россия");
            authorDao.save(author);

            // Создание книги
            Book book = new Book();
            book.setTitle("Война и мир");
            book.setPublishedYear(1869);
            book.setAuthorId(author.getId());
            bookDao.save(book);

            // Чтение данных
            Author savedAuthor = authorDao.findById(author.getId()).orElseThrow();
            System.out.println("Автор: " + savedAuthor.getName());

            List<Book> books = bookDao.findByAuthorId(author.getId());
            books.forEach(b -> System.out.println("Книга: " + b.getTitle()));
        }

    }
}