package com.lcwd.user.service.externalServices;

import com.lcwd.user.service.entities.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

/*We are annotating it with @Service because we have autowired it in testing package
 otherwise there is no need to annotate it.*/
@Service
@FeignClient(name ="RATINGSERVICE")
public interface RatingService {

    // Get rating. It calls getRating method of Rating project
    @GetMapping("/ratings/{ratingId}")
    public Rating getRating(@PathVariable("ratingId") String ratingId);

    // Create rating. We are testing it by making a method in test package of User project
    @PostMapping("/ratings/")
    public Rating createRating(Rating rating);

    //Update rating
    @PutMapping("/ratings/ratingId")
    public Rating updateRating(Rating rating, @PathVariable("ratingId") String ratingId);

    //Delete rating
    @DeleteMapping("/ratings/{ratingId}")
    public void deleteRating(@PathVariable("ratingId") String ratingId);
}
