package com.youlai.boot.dish.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("order_item")
public class OrderItem {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String orderId;

    private String dishId;

    private Integer quantity;

    private Double price;
}
