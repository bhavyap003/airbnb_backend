package com.javabasics.projects.airbnb.service;

import com.javabasics.projects.airbnb.dto.RoomDto;

import java.util.List;

public interface RoomService {

    RoomDto createNewRoom(Long hotelId, RoomDto roomDto);

    List<RoomDto> getAllRoomsInHotel(Long hotelId);

    RoomDto getRoomsById(Long roomId);

    void deleteRoomById(Long roomId);
}
