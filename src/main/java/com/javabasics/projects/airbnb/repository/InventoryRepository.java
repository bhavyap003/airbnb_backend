package com.javabasics.projects.airbnb.repository;

import com.javabasics.projects.airbnb.entity.Inventory;
import com.javabasics.projects.airbnb.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    void deleteByDateAfterAndRoom(LocalDate date, Room room);
}
