package com.example.profile;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class ProfileService {
    private final ProfileRepository repo;

    public ProfileService(ProfileRepository repo) {
        this.repo = repo;
    }

    @Transactional(readOnly = true)
    public List<Profile> list() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public Profile get(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found"));
    }

    @Transactional
    public Profile create(ProfileRequest req) {
        if (repo.existsByEmail(req.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        Profile p = new Profile(req.name(), req.email(), req.phone());
        return repo.save(p);
    }

    @Transactional
    public Profile update(Long id, ProfileRequest req) {
        Profile existing = get(id);
        if (!existing.getEmail().equals(req.email()) && repo.existsByEmail(req.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        existing.setName(req.name());
        existing.setEmail(req.email());
        existing.setPhone(req.phone());
        return repo.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found");
        }
        repo.deleteById(id);
    }
}
