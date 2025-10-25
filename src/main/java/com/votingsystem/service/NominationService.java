package com.votingsystem.service;

import com.votingsystem.entity.Nomination;
import com.votingsystem.repository.NominationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NominationService {

    private final NominationRepository nominationRepository;

    public NominationService(NominationRepository nominationRepository) { this.nominationRepository = nominationRepository; }

    public Nomination create(Nomination nomination) { return nominationRepository.save(nomination); }

    public List<Nomination> getAll() { return nominationRepository.findAll(); }

    public Optional<Nomination> getById(Integer id) { return nominationRepository.findById(id); }

    public Nomination update(Nomination nomination) { return nominationRepository.save(nomination); }

    public void delete(Integer id) { nominationRepository.deleteById(id); }
}
