package com.Mappings.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Mappings.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
