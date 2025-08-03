package com.clone.MetaTrader5.repository;

import com.clone.MetaTrader5.model.Order;
import com.clone.MetaTrader5.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
    List<Order> findByUserEmail(String email);
    List<Order> findByUser(User user);
}
