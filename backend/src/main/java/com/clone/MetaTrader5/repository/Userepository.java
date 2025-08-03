package com.clone.MetaTrader5.repository;

import com.clone.MetaTrader5.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Userepository extends JpaRepository<User,Long> {
    User findByUserName(String username);
    boolean existsByEmail(String email);
    boolean existsByUserName(String userName);
    User findByEmailIgnoreCaseAndPassword(String email,String password);
    User findByEmail(String email);
}
