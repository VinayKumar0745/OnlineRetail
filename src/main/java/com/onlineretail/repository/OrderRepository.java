package com.onlineretail.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.onlineretail.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long>{

}
