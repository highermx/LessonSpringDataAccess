package org.example.dao;


import org.example.model.Author;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;

public class JdbcAuthorDao implements AuthorDao {
    private final JdbcTemplate jdbcTemplate;

    public JdbcAuthorDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void save(Author author) {
        String sql = "INSERT INTO authors (name, country) VALUES (?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[]{"id"});
            ps.setString(1, author.getName());
            ps.setString(2, author.getCountry());
            return ps;
        }, keyHolder);
        author.setId(keyHolder.getKey().longValue());
    }

    @Override
    public Optional<Author> findById(Long id) {
        String sql = "SELECT * FROM authors WHERE id = ?";
        return jdbcTemplate.query(sql, new AuthorRowMapper(), id)
                .stream()
                .findFirst();
    }

    @Override
    public List<Author> findAll() {
        return jdbcTemplate.query("SELECT * FROM authors", new AuthorRowMapper());
    }

    @Override
    public void update(Author author) {
        jdbcTemplate.update(
                "UPDATE authors SET name = ?, country = ? WHERE id = ?",
                author.getName(), author.getCountry(), author.getId()
        );
    }

    @Override
    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM authors WHERE id = ?", id);
    }
}
