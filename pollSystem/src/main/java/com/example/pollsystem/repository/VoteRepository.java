package com.example.pollsystem.repository;

import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

import com.example.pollsystem.model.VoteItem;

@Repository
public class VoteRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<VoteItem> getVoteItems() {
        return jdbcTemplate.query(
                "CALL sp_get_vote_items()",
                (rs, rowNum) -> {
                    VoteItem item = new VoteItem();
                    item.setItemId(rs.getInt("item_id"));
                    item.setItemName(rs.getString("item_name"));
                    item.setVoteCount(rs.getInt("vote_count"));
                    return item;
                }
        );
    }

    public void vote(String voterName, Integer itemId) {
        jdbcTemplate.update(
                "CALL sp_vote(?, ?)",
                voterName,
                itemId
        );
    }
}
