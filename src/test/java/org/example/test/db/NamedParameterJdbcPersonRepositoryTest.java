package org.example.test.db;

import org.example.test.infra.dto.Person;
import org.example.test.infra.repository.NamedParameterJdbcPersonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@JdbcTest // 1. 關鍵：啟動最小化的 Spring 環境，自動配置 H2 記憶體資料庫
class NamedParameterJdbcPersonRepositoryTest {

    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate; // 2. 自動注入 Spring 幫你準備好的 Template

    private NamedParameterJdbcPersonRepository repository;

    @BeforeEach
    void setUp() {
        // 3. 只需要將自動生成的 jdbcTemplate 傳給 Repository 即可
        repository = new NamedParameterJdbcPersonRepository(jdbcTemplate);

        // 注意：這裡不需要呼叫 repository.createTable() 了，
        // 因為 Spring Boot 發現 schema.sql 會自動幫你執行。
    }

    @Test
    void shouldSaveAndFindPerson() {
        Person person = new Person(101L, "H2 User", 25);
        repository.save(person);

        Optional<Person> result = repository.findById(101L);

        assertTrue(result.isPresent());
        assertEquals("H2 User", result.get().getName());
    }
}