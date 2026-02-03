package org.example.test.db;

import org.example.test.infra.dto.Person;
import org.example.test.infra.repository.NamedParameterJdbcPersonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

//@JdbcTest
//@Sql("/schema.sql")
class PureNamedParameterJdbcPersonRepositoryTest {

    private NamedParameterJdbcPersonRepository repository;

    @BeforeEach
    void setUp() {
//        initSQLLite();
        initH2();
    }

    private void initH2() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.h2.Driver");
        // H2 的記憶體模式，DB_CLOSE_DELAY=-1 確保只要 JVM 沒關，資料就不會消失
        dataSource.setUrl("jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1");

        NamedParameterJdbcTemplate jdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
        repository = new NamedParameterJdbcPersonRepository(jdbcTemplate);

        repository.createTable();
    }

    private void initSQLLite() {
        // 使用 SingleConnectionDataSource，它會攔截 close() 請求
        // 確保 createTable 完後，連線不會真的斷開，記憶體資料就不會消失
        SingleConnectionDataSource dataSource = new SingleConnectionDataSource();
        dataSource.setDriverClassName("org.sqlite.JDBC");
        dataSource.setUrl("jdbc:sqlite::memory:");
        dataSource.setSuppressClose(true); // 關鍵：禁止關閉連線

        NamedParameterJdbcTemplate jdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
        repository = new NamedParameterJdbcPersonRepository(jdbcTemplate);

        repository.createTable();
    }


    @Test
    void shouldSaveAndFindPerson() {
        Person person = new Person(101L, "Spring User", 30);
        repository.save(person);

        Optional<Person> result = repository.findById(101L);

        assertTrue(result.isPresent());
        assertEquals("Spring User", result.get().getName());
        assertEquals(30, result.get().getAge());
    }
}