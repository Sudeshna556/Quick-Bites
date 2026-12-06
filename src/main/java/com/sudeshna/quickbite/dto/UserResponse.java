package com.sudeshna.quickbite.dto;

import lombok.Getter;
import lombok.Setter;

@Getter

public class UserResponse {
//    private Long id;
    private String email;

    public UserResponse( String email) {
//        this.id = id;
        this.email = email;
    }

}
