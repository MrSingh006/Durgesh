package com.lcwd.hotel.controller;

import com.lcwd.hotel.entities.Hotel;
import com.lcwd.hotel.payload.ApiResponse;
import com.lcwd.hotel.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotel")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    @PostMapping("/")
    public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel)
    {
        Hotel createdHotel = this.hotelService.createHotel(hotel);
        return new ResponseEntity<Hotel>(createdHotel, HttpStatus.CREATED);
    }

    @PutMapping("/{hotelId}")
    public ResponseEntity<Hotel> updateHotel(@PathVariable String hotelId, @RequestBody Hotel hotel)
    {
        Hotel updatedHotel = this.hotelService.updateHotel(hotelId,hotel);
        return new ResponseEntity<Hotel>(updatedHotel, HttpStatus.OK);
    }

    @GetMapping("/{hotelId}")
    public ResponseEntity<Hotel> getSingleHotel(@PathVariable String hotelId)
    {
        Hotel singleHotel = this.hotelService.getSingleHotel(hotelId);
        return new ResponseEntity<Hotel>(singleHotel, HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<Hotel>> getAllHotels()
    {
        List<Hotel> allHotels = this.hotelService.getAllHotels();
        return new ResponseEntity<List<Hotel>>(allHotels, HttpStatus.OK);
    }

    @DeleteMapping("/{hotelId}")
    public ResponseEntity<ApiResponse> deleteHotel(@PathVariable String hotelId)
    {
        this.hotelService.deleteHotel(hotelId);
        return new ResponseEntity<ApiResponse>
                (new ApiResponse("Hotel has been deleted",true), HttpStatus.OK);
    }
}
