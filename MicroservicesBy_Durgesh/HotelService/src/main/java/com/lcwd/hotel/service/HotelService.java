package com.lcwd.hotel.service;

import com.lcwd.hotel.entities.Hotel;

import java.util.List;

public interface HotelService {

    public Hotel createHotel(Hotel hotel);
    public Hotel updateHotel(String hotelId, Hotel hotel);
    public Hotel getSingleHotel(String hotelId);
    public List<Hotel> getAllHotels();
    public void deleteHotel(String hotelId);
}
