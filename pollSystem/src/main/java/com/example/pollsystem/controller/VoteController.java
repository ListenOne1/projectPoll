package com.example.poll.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import java.util.List;

import com.example.pollsystem.service.VoteService;
import com.example.pollsystem.model.VoteItem;

@RestController
@RequestMapping("/api/votes")
public class VoteController {

    @Autowired
    private VoteService voteService;

    @GetMapping("/items")
    public List<VoteItem> getVoteItems() {
        return voteService.getVoteItems();
    }

    @PostMapping
    public ResponseEntity<String> vote(
            @RequestParam String voterName,
            @RequestParam List<Integer> itemIds
    ) {
        voteService.vote(voterName, itemIds);
        return ResponseEntity.ok("Vote success");
    }
}
