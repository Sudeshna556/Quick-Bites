package com.sudeshna.quickbite.entity;

import com.sudeshna.quickbite.enums.DietType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;

@Entity
@Table(name = "menu_items")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank
    private String name;

    @NotBlank
    private String Description;

    @NotBlank
    private float price;

    @Enumerated(EnumType.STRING) // *
    private DietType dietType;

    @ManyToOne
    @JoinColumn(name = "restaurant_id") //*
    private Restaurants restaurants;




}
