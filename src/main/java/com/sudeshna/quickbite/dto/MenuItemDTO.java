package com.sudeshna.quickbite.dto;

import com.sudeshna.quickbite.enums.DietType;
import lombok.Getter;

@Getter

public class MenuItemDTO {
    private String name;

    private Double price;

    private String description;

    private DietType dietType;

    private Long restaurantId;
}
