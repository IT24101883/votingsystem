package com.votingsystem.repository;

import com.votingsystem.entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultRepository extends JpaRepository<Result, Integer> {
    List<Result> findByAwardCategoryAwardId(Integer awardId);
}
