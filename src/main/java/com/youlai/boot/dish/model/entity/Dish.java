package com.youlai.boot.dish.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("dish")
public class Dish {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String name;

    private Double price;

    private String category;

    private String description;

    private String ingredients;

    private String image;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
