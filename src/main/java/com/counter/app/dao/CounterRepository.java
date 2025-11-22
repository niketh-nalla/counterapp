package com.counter.app.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CounterRepository {

    private final JdbcTemplate jdbcTemplate;

    public CounterRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void increment() {
        jdbcTemplate.update("UPDATE counter SET count = count + 1 WHERE id = 1");
    }

    public int getCount() {
        return jdbcTemplate.queryForObject("SELECT count FROM counter WHERE id = 1", Integer.class);
    }
}
