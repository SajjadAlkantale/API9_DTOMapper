package com.sajjad.API9_DTOMapper;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sajjad.API9_DTOMapper.User;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    Page<User> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String namePart, String emailPart, Pageable pageable);

}
