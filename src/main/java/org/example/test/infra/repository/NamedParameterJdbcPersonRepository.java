package org.example.test.infra.repository;

import org.example.test.infra.dto.Person;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;

@Repository
public class NamedParameterJdbcPersonRepository {
    private final NamedParameterJdbcTemplate jdbcTemplate;

    // 定義 RowMapper，負責將資料庫結果轉換為實體物件
    private final RowMapper<Person> personRowMapper = (rs, rowNum) -> new Person(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getInt("age")
    );

    public NamedParameterJdbcPersonRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS people (id INTEGER PRIMARY KEY, name TEXT, age INTEGER)";
        jdbcTemplate.getJdbcOperations().execute(sql);
    }

    public void save(Person person) {
        String sql = "INSERT INTO people(id, name, age) VALUES(:id, :name, :age)";
        // 使用 MapSqlParameterSource 綁定具名參數
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", person.getId())
                .addValue("name", person.getName())
                .addValue("age", person.getAge());

        jdbcTemplate.update(sql, params);
    }

    public Optional<Person> findById(Long id) {
        String sql = "SELECT id, name, age FROM people WHERE id = :id";
        Map<String, Object> params = Map.of("id", id);

        // 使用 query().stream().findFirst() 是處理 Optional 的優雅寫法
        return jdbcTemplate.query(sql, params, personRowMapper)
                .stream()
                .findFirst();
    }
}
