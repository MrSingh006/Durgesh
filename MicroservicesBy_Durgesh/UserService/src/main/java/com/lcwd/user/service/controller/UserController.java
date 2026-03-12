package com.lcwd.user.service.controller;

import com.lcwd.user.service.entities.User;
import com.lcwd.user.service.payload.ApiResponse;
import com.lcwd.user.service.services.UserService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class    UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/")
    public ResponseEntity<User> createUser(@RequestBody User user)
    {
        User createdUser = this.userService.createUser(user);
        return new ResponseEntity<User>(createdUser, HttpStatus.CREATED);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<User> updateUser(@PathVariable String userId,@RequestBody User user)
    {
        User updatedUser = this.userService.updateUser(userId,user);
        return new ResponseEntity<User>(updatedUser,HttpStatus.OK);
    }

    /* We are writing @CircuitBreaker over this method because it calls rating and hotel services
     * it is mandatory to write a name of our circuitBreaker. We can also write fallback method
     * that will run when circuit will break(open)*/

    int retryCount = 0;
    @GetMapping("/{userId}")
//    @CircuitBreaker(name = "ratingHotelBreaker",fallbackMethod = "ratingHotelFallback")
//    @Retry(name = "ratingHotelRetry",fallbackMethod = "ratingHotelFallback")
    @RateLimiter(name = "userRateLimiter",fallbackMethod = "ratingHotelFallback")
    public ResponseEntity<User> getSingleUser(@PathVariable String userId)
    {
        System.out.println("Retry counter: "+retryCount);
        retryCount++;
        User singleUser = this.userService.getSingleUser(userId);
        return new ResponseEntity<User>(singleUser,HttpStatus.OK);
    }

    /* Creating fallback method for our circuitBreaker. It's return type should be same
     * as the return type of the method on which we are using it.*/
    public ResponseEntity<User> ratingHotelFallback(String userId,Exception ex)
    {
        System.out.println("Fallback is execute because service is down: "+ex);
        retryCount =0;
        User user = new User();
        user.setUserId("123");
        user.setName("Fallback");
        user.setEmail("demo");
        user.setAbout("....");
        return new ResponseEntity<User>(user,HttpStatus.OK);
    }


    @GetMapping("/")
    public ResponseEntity<List<User>> getAllUsers()
    {
        List<User> allUsers = this.userService.getAllUsers();
        return new ResponseEntity<List<User>>(allUsers,HttpStatus.OK);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable String userId)
    {
        this.userService.deleteUser(userId);
        return new ResponseEntity<ApiResponse>
                (new ApiResponse("User deleted Successfully",true),HttpStatus.OK);
    }
}
