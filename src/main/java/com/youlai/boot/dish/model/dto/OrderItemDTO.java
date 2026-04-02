package com.youlai.boot.dish.model.dto;

import lombok.Data;

@Data
public class OrderItemDTO {

    private String id;

    private String dishId;

    private String name;

    private Double price;

    private Integer quantity;

    private String image;
}
