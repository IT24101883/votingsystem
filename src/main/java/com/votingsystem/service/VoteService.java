package com.votingsystem.service;

import com.votingsystem.entity.Vote;
import com.votingsystem.repository.VoteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VoteService {

    private final VoteRepository voteRepository;

    public VoteService(VoteRepository voteRepository) { this.voteRepository = voteRepository; }

    public Vote create(Vote vote) { return voteRepository.save(vote); }

    public List<Vote> getAll() { return voteRepository.findAll(); }

    public Optional<Vote> getById(Integer id) { return voteRepository.findById(id); }

    public Vote update(Vote vote) { return voteRepository.save(vote); }

    public void delete(Integer id) { voteRepository.deleteById(id); }

    public List<Vote> getByUser(Integer userId) { return voteRepository.findByUserUserId(userId); }
}
