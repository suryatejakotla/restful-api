package com.Restfulservices.rest_api.jpa;

import com.Restfulservices.rest_api.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserJpaRepo extends JpaRepository<User,Integer> {
}
