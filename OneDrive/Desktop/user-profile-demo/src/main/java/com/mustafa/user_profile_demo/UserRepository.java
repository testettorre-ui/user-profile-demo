package com.mustafa.user_profile_demo;

import org.springframework.data.jpa.repository.JpaRepository;



public interface UserRepository
        extends JpaRepository<User, Long> {

}
