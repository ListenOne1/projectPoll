package com.example.pollsystem.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import com.example.pollsystem.repository.VoteRepository;
import com.example.pollsystem.model.VoteItem;

@Service
public class VoteService {

    @Autowired
    private VoteRepository voteRepository;

    public List<VoteItem> getVoteItems() {
        return voteRepository.getVoteItems();
    }

    public void vote(String voterName, List<Integer> itemIds) {
        for (Integer itemId : itemIds) {
            voteRepository.vote(voterName, itemId);
        }
    }
}

