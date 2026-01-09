package com.VishwjeetSaroj.user_service.userRepository;

import com.VishwjeetSaroj.user_service.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userRepository extends JpaRepository<User,Long> {
    User findByUserName(String email);
}
