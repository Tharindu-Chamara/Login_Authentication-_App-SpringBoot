package edu.icet.auth.repository;

import edu.icet.auth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository  extends JpaRepository<User,Integer>{

    User findByUserName(String name);
}
