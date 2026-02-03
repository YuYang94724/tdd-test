package org.example.test.db;

import org.example.test.infra.dto.Person;
import org.example.test.infra.repository.JDBCPersonRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class JDBCPersonRepositoryTest {

    private Connection connection;
    private JDBCPersonRepository repository;

    @BeforeEach
    void setUp() throws SQLException {
        // 1. 建立記憶體資料庫連線
        connection = DriverManager.getConnection("jdbc:sqlite::memory:");
        repository = new JDBCPersonRepository(connection);

        // 2. 初始化資料表
        repository.createTable();
    }

    @AfterEach
    void tearDown() throws SQLException {
        // 3. 測試結束關閉連線，資料會自動清空
        if (connection != null) {
            connection.close();
        }
    }

    @Test
    @DisplayName("應該能成功儲存並讀取 Person 資料")
    void testSaveAndFindById() throws SQLException {
        // Arrange
        Person person = new Person(1L, "Gemini", 25);

        // Act
        repository.save(person);
        Optional<Person> found = repository.findById(1L);

        // Assert
        assertTrue(found.isPresent());
        assertEquals("Gemini", found.get().getName());
        assertEquals(25, found.get().getAge());
    }

    @Test
    @DisplayName("當尋找不存在的 ID 時應回傳 Empty")
    void testFindNonExistentPerson() throws SQLException {
        Optional<Person> found = repository.findById(99L);
        assertFalse(found.isPresent());
    }
}
