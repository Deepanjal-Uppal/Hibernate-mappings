package com.Mappings.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Mappings.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}
