package com.javabasics.projects.airbnb.repository;

import com.javabasics.projects.airbnb.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
}
