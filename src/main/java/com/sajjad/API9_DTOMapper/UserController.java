package com.sajjad.API9_DTOMapper;

import org.hibernate.usertype.UserCollectionType;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public PageResponse<UserResponse> getPage(
            @PageableDefault(size = 10) Pageable pageable,
            @RequestParam(value = "q", required = false) String q) {
        var page = service.getPage(pageable, q);
        List<UserResponse> content = page.getContent().stream()
                .map(UserMapper::tResponse).toList();

        return new PageResponse<>(content,
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast(),
                page.getNumberOfElements());
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable Long id) {
        return UserMapper.tResponse(service.getByID(id));
    }

    @PostMapping
    public UserResponse create(@Valid @RequestBody UserRequest req) {
        User created = service.create(UserMapper.toEntity(req));
        return UserMapper.tResponse(created);
    }

    @PutMapping("/{id}")
    public UserResponse update(@PathVariable Long id, @Valid @RequestBody UserUpdateRequest req) {
        User existing = service.getByID(id);
        UserMapper.apply(req, existing);
        User saved = service.update(id, existing);
        return UserMapper.tResponse(saved);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
