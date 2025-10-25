package com.votingsystem.service;

import com.votingsystem.entity.AwardCategory;
import com.votingsystem.repository.AwardCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AwardCategoryService {

    private final AwardCategoryRepository awardCategoryRepository;

    public AwardCategoryService(AwardCategoryRepository awardCategoryRepository) {
        this.awardCategoryRepository = awardCategoryRepository;
    }

    public AwardCategory create(AwardCategory category) { return awardCategoryRepository.save(category); }

    public List<AwardCategory> getAll() { return awardCategoryRepository.findAll(); }

    public Optional<AwardCategory> getById(Integer id) { return awardCategoryRepository.findById(id); }

    public AwardCategory update(AwardCategory category) { return awardCategoryRepository.save(category); }

    public void delete(Integer id) { awardCategoryRepository.deleteById(id); }
}
