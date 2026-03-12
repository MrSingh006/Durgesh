package com.lcwd.user.service.entities;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Rating {

    /*We are making separate classes or Rating and Hotel inside userService because
    1) we want their data 2) we do not want to couple both projects as they are independent projects
    that do not know about each other*/

    private String ratingId;
    private String userId;
    private String hotelId;
    private int rating;
    private String feedback;
// we need to get hotel also from rating
    private Hotel hotel;
}
