package com.lcwd.rating.service;

import com.lcwd.rating.entities.Rating;

import java.util.List;

public interface RatingService {
    public Rating createRating(Rating rating);
    public Rating getSingleRating(String ratingId);
    public List<Rating> getAllRatings();
    public List<Rating> getAllRatingsByUserId(String userId);
    public List<Rating> getAllRatingsByHotelId(String hotelId);
}
