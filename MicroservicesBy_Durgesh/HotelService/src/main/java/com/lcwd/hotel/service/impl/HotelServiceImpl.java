package com.lcwd.hotel.service.impl;

import com.lcwd.hotel.entities.Hotel;
import com.lcwd.hotel.exception.ResourceNotFoundException;
import com.lcwd.hotel.repository.HotelRepository;
import com.lcwd.hotel.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public Hotel createHotel(Hotel hotel) {
        String randomHotelId = UUID.randomUUID().toString();
        hotel.setHotelId(randomHotelId);

        return this.hotelRepository.save(hotel);
    }

    @Override
    public Hotel updateHotel(String hotelId, Hotel hotel) {
        Hotel updatedHotel = this.hotelRepository.findById(hotelId)
                .orElseThrow(()->new ResourceNotFoundException("Hotel","Id",hotelId));
        updatedHotel.setName(hotel.getName());
        updatedHotel.setLocation(hotel.getLocation());
        updatedHotel.setAbout(hotel.getAbout());
        return this.hotelRepository.save(updatedHotel);
    }

    @Override
    public Hotel getSingleHotel(String hotelId) {
        return this.hotelRepository.findById(hotelId)
                .orElseThrow(()->new ResourceNotFoundException("Hotel","Id",hotelId));
    }

    @Override
    public List<Hotel> getAllHotels() {
        return this.hotelRepository.findAll();
    }

    @Override
    public void deleteHotel(String hotelId) {
        Hotel deleteHotel = this.hotelRepository.findById(hotelId)
                .orElseThrow(()->new ResourceNotFoundException("Hotel","Id",hotelId));
        this.hotelRepository.delete(deleteHotel);
    }
}
