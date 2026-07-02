package com.javabasics.projects.airbnb.service;

import com.javabasics.projects.airbnb.entity.Room;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteFutureInventories(Room room);

}
