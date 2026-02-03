package org.example.test.infra.repository;

import org.example.test.infra.dto.Person;

import java.sql.*;
import java.util.Optional;


public class JDBCPersonRepository {
    private final Connection connection;

    public JDBCPersonRepository(Connection connection) {
        this.connection = connection;
    }

    public void createTable() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS people (id INTEGER PRIMARY KEY, name TEXT, age INTEGER)";
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        }
    }

    public void save(Person person) throws SQLException {
        String sql = "INSERT INTO people(id, name, age) VALUES(?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, person.getId());
            pstmt.setString(2, person.getName());
            pstmt.setInt(3, person.getAge());
            pstmt.executeUpdate();
        }
    }

    public Optional<Person> findById(Long id) throws SQLException {
        String sql = "SELECT * FROM people WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(new Person(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getInt("age")
                ));
            }
        }
        return Optional.empty();
    }
}