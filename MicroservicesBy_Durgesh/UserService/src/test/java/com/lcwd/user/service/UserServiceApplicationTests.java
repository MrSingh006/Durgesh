package com.lcwd.user.service;

import com.lcwd.user.service.entities.Rating;
import com.lcwd.user.service.externalServices.RatingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserServiceApplicationTests {

	@Test
	void contextLoads() {
	}

	@Autowired
	private RatingService ratingService;

	@Test
	void createRating()
	{
//		Rating rating = new Rating();
//		rating.setRating(10);
//		rating.setFeedback("This is rating using Feign Client");
//		Rating savedRating = this.ratingService.createRating(rating);

		Rating rating = Rating.builder().rating(10).userId("")
				.hotelId("").feedback("Rating created using feign").build();
		Rating savedRating  = this.ratingService.createRating(rating);
		System.out.println("New Feign rating created"+savedRating);
	}

}
