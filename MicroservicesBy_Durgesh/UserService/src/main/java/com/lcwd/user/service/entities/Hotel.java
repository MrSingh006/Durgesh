package com.lcwd.user.service.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Hotel {
    /*We are making separate classes or Rating and Hotel inside userService because
    1) we want their data 2) we do not want to couple both projects as they are independent projects
    that do not know about each other*/

    private String hotelId;
    private String name;
    private String location;
    private String about;
}
