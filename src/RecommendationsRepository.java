
package com.bank;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class RecommendationsRepository {

    private final JdbcTemplate jdbcTemplate;

    public RecommendationsRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int getRandomTransactionAmount(UUID user) {
        String sql = "SELECT amount FROM transactions WHERE user_id = ? LIMIT 1";
        Integer result = jdbcTemplate.queryForObject(sql, Integer.class, user);
        return result != null ? result : 0;
    }
}
