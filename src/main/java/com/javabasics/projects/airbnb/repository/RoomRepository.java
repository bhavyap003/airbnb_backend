package com.javabasics.projects.airbnb.repository;

import com.javabasics.projects.airbnb.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Long> {
}
