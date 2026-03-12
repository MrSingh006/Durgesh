package com.lcwd.user.service.services.impl;

import com.lcwd.user.service.entities.Hotel;
import com.lcwd.user.service.entities.Rating;
import com.lcwd.user.service.entities.User;
import com.lcwd.user.service.exception.ResourceNotFoundException;
import com.lcwd.user.service.externalServices.HotelService;
import com.lcwd.user.service.repositories.UserRepository;
import com.lcwd.user.service.services.UserService;
import com.netflix.discovery.converters.Auto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;

    private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User createUser(User user) {
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);

        return this.userRepository.save(user);
    }

    @Override
    public User updateUser(String userId, User user) {
        User singleUser = this.userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "Id", userId));
        singleUser.setName(user.getName());
        singleUser.setEmail(user.getEmail());
        singleUser.setAbout(user.getAbout());

        return this.userRepository.save(singleUser);
    }

    @Override
    public User getSingleUser(String userId) {
        User singleUser = this.userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "Id", userId));
        /*
         * Now our requirement is if we call single user we should get its ratings. To
         * do that we will use Rest Template it will take the URL of
         * Rating-Service(getRatingByUserID) and basically link our user service with
         * rating service
         */

        /*
         * Here also the problem lies that our URL is hard coded so if the server or
         * port of rating service change our method will not work. So instead we will
         * map user service with name of rating service instead of localhost:8083
         * and add @LoadBalanced in MyConfig file
         */

//        Rating[] userRatingArray = this.restTemplate.
//                getForObject("http://localhost:8083/ratings/user/" + singleUser.getUserId(), Rating[].class);

        // List of Rating Array without Hotel information. (Lecture :12,13)
        Rating[] userRatingArray = this.restTemplate.
                getForObject("http://RATINGSERVICE/ratings/user/" + singleUser.getUserId(), Rating[].class);

        List<Rating> userRatingList = Arrays.stream(userRatingArray).toList();

        // this is for logging only
        logger.info("{}",userRatingList);

        // List of Rating Array with Hotel information
        List<Rating> ratingWithHotel = userRatingList.stream()
                .map(rating->{
                    // api call to hotel service to get hotel using restTemplate
//                    ResponseEntity<Hotel> forEntity = this.restTemplate.
//                            getForEntity("http://HOTELSERVICE/hotel/" + rating.getHotelId(), Hotel.class);
//                    Hotel hotel = forEntity.getBody();
//                    logger.info("response status code {}",forEntity.getStatusCode());

                    // api call to hotel service to get hotel using FeignClient
                    Hotel hotel = hotelService.getHotel(rating.getHotelId());

                    // set hotel to rating
                    rating.setHotel(hotel);
                    // return rating
                    return rating;})
                .collect(Collectors.toList());

        // Adding rating with hotel information to user
        singleUser.setRatings(ratingWithHotel);

        return singleUser;
    }

    @Override
    public List<User> getAllUsers() {
        List<User> allUsers = this.userRepository.findAll();
        return allUsers;
    }

    @Override
    public void deleteUser(String userId) {
        User existingUser = this.userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "Id", userId));
        this.userRepository.delete(existingUser);
    }
}
