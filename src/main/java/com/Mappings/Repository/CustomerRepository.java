package com.Mappings.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Mappings.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long>{

}
