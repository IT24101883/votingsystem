package com.votingsystem.service;

import com.votingsystem.entity.Result;
import com.votingsystem.repository.ResultRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ResultService {

    private final ResultRepository resultRepository;

    public ResultService(ResultRepository resultRepository) { this.resultRepository = resultRepository; }

    public Result create(Result result) { return resultRepository.save(result); }

    public List<Result> getAll() { return resultRepository.findAll(); }

    public Optional<Result> getById(Integer id) { return resultRepository.findById(id); }

    public Result update(Result result) { return resultRepository.save(result); }

    public void delete(Integer id) { resultRepository.deleteById(id); }
}
