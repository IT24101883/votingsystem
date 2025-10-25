package com.votingsystem.repository;

import com.votingsystem.entity.AwardCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AwardCategoryRepository extends JpaRepository<AwardCategory, Integer> {
}
