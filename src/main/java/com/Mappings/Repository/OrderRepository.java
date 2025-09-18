package com.Mappings.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Mappings.entity.CustomerOrder;

public interface OrderRepository extends JpaRepository<CustomerOrder, Long>{

}
