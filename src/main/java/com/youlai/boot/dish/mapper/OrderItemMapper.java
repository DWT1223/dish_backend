package com.youlai.boot.dish.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.youlai.boot.dish.model.entity.OrderItem;
import com.youlai.boot.dish.model.dto.OrderItemDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OrderItemMapper extends BaseMapper<OrderItem> {

    List<OrderItemDTO> selectOrderItemsByOrderId(@Param("orderId") String orderId);

    OrderItem selectOrderItemByDishId(@Param("orderId") String orderId, @Param("dishId") String dishId);
}
