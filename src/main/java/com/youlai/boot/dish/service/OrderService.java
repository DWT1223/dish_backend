package com.youlai.boot.dish.service;

import com.youlai.boot.dish.model.dto.OrderDTO;
import com.youlai.boot.dish.model.dto.OrderItemDTO;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

public interface OrderService {

    OrderDTO getCurrentOrder();

    OrderItemDTO addOrderItem(OrderItemDTO orderItemDTO);

    OrderItemDTO updateOrderItem(String id, OrderItemDTO orderItemDTO);

    void deleteOrderItem(String id);

    void deleteOrderItems(List<String> ids);

    OrderDTO submitOrder();

    // 已提交订单相关方法
    Object getOrderPage(Integer pageNum, Integer pageSize, String orderNo, String status, String createTime);

    OrderDTO getOrderById(String id);

    void deleteOrders(String ids);

    void exportOrders(HttpServletResponse response, String orderNo, String status, String createTime);
}
