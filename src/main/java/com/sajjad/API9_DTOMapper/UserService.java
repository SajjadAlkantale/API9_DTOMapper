package com.sajjad.API9_DTOMapper;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public Page<User> getPage(Pageable pageable, String q) {

        if (q == null || q.isBlank()) {
            return repo.findAll(pageable);
        }
        String term = q.trim();
        return repo.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(term, term, pageable);

    }

    public User getByID(Long id) {

        return repo.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not Found"));
    }

    public User create(User u) {

        if (repo.existsByEmail(u.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "email Alrady exist");

        }
        u.setID(null);
        return repo.save(u);

    }

    public User update(Long id, User updated) {
        User existing = repo.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "user not found"));
        if (!updated.getEmail().equals(existing.getEmail()) && repo.existsByEmail(updated.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "enmail already exist");
        }
        existing.setNAme(updated.getName());
        existing.setEmail(updated.getEmail());
        return repo.save(existing);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not found");

        }
        repo.deleteById(id);
    }
}
