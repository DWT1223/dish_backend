package com.youlai.boot.dish.model.dto;

import lombok.Data;

import java.util.List;

@Data
public class DishDTO {

    private String id;

    private String name;

    private Double price;

    private String category;

    private String description;

    private List<String> ingredients;

    private String image;
}
