package com.youlai.boot.dish.model.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderDTO {

    private String id;

    private String orderNo;

    private Double totalPrice;

    private String status;

    private LocalDateTime createdAt;

    private List<OrderItemDTO> items;

    private Integer itemCount;
}
