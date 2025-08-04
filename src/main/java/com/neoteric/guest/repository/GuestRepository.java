package com.neoteric.guest.repository;

import com.neoteric.guest.entity.GuestEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface GuestRepository extends JpaRepository<GuestEntity,Long> {
  boolean existsByName(String name);
  GuestEntity findByName(String name);

}
