package com.lcwd.rating.controller;

import com.lcwd.rating.entities.Rating;
import com.lcwd.rating.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @PostMapping("/")
    public ResponseEntity<Rating> createRating(@RequestBody Rating rating)
    {
        Rating createdRating = this.ratingService.createRating(rating);
        return new ResponseEntity<Rating>(createdRating, HttpStatus.CREATED);
    }

    @GetMapping("/{ratingId}")
    public ResponseEntity<Rating> getSingleRating(@PathVariable String ratingId)
    {
        Rating singleRating = this.ratingService.getSingleRating(ratingId);
        return new ResponseEntity<Rating>(singleRating, HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<Rating>> getAllRatings()
    {
        List<Rating> allRating = this.ratingService.getAllRatings();
        return new ResponseEntity<List<Rating>>(allRating, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Rating>> getAllRatingsByUserId(@PathVariable String userId)
    {
        List<Rating> allRatingByUser = this.ratingService.getAllRatingsByUserId(userId);
        return new ResponseEntity<List<Rating>>(allRatingByUser, HttpStatus.OK);
    }

    @GetMapping("/hotel/{hotelId}")
    public ResponseEntity<List<Rating>> getAllRatingsByHotelId(@PathVariable String hotelId)
    {
        List<Rating> allRatingByHotel = this.ratingService.getAllRatingsByHotelId(hotelId);
        return new ResponseEntity<List<Rating>>(allRatingByHotel, HttpStatus.OK);
    }
}
