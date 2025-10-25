package com.votingsystem.repository;

import com.votingsystem.entity.Nomination;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NominationRepository extends JpaRepository<Nomination, Integer> {
    List<Nomination> findByAwardCategoryAwardId(Integer awardId);
}
