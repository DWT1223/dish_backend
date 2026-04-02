package com.youlai.boot.dish.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.youlai.boot.dish.model.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {

    Order selectCurrentOrder();

    List<Order> selectOrderPage(
            @Param("pageNum") Integer pageNum,
            @Param("pageSize") Integer pageSize,
            @Param("orderNo") String orderNo,
            @Param("status") String status,
            @Param("createTime") String createTime
    );

    int selectOrderCount(
            @Param("orderNo") String orderNo,
            @Param("status") String status,
            @Param("createTime") String createTime
    );

    Order selectOrderById(@Param("id") String id);
}
