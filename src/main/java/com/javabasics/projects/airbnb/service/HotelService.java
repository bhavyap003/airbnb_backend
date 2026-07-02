package com.javabasics.projects.airbnb.service;

import com.javabasics.projects.airbnb.dto.HotelDto;
import com.javabasics.projects.airbnb.entity.Hotel;

public interface HotelService {

    HotelDto createNewHotel(HotelDto hotelDto);

    HotelDto getHotelById(Long id);

    HotelDto updateHotelById(Long id, HotelDto hotelDto);

    void deleteHotelById(Long id);

    void activateHotel(Long hotelId);

}
