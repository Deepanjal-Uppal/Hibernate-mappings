package com.Mappings.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Mappings.entity.Profile;

public interface ProfileRepository extends JpaRepository<Profile, Long>{

}
