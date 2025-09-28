package com._9.BTTuan09.repository;

import com._9.BTTuan09.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}