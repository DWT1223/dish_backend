package com.youlai.boot.dish.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.youlai.boot.dish.mapper.DishMapper;
import com.youlai.boot.dish.mapper.OrderMapper;
import com.youlai.boot.dish.mapper.OrderItemMapper;
import com.youlai.boot.dish.model.dto.OrderDTO;
import com.youlai.boot.dish.model.dto.OrderItemDTO;
import com.youlai.boot.dish.model.entity.Dish;
import com.youlai.boot.dish.model.entity.Order;
import com.youlai.boot.dish.model.entity.OrderItem;
import com.youlai.boot.dish.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;
    private final DishMapper dishMapper;

    @Override
    public OrderDTO getCurrentOrder() {
        Order order = orderMapper.selectCurrentOrder();
        if (order == null) {
            // 如果没有待处理订单，创建一个新的
            order = createNewOrder();
        }
        return convertToDTO(order);
    }

    @Override
    @Transactional
    public OrderItemDTO addOrderItem(OrderItemDTO orderItemDTO) {
        Order order = orderMapper.selectCurrentOrder();
        if (order == null) {
            order = createNewOrder();
        }

        // 检查菜品是否已在订单中
        OrderItem existingItem = orderItemMapper.selectOrderItemByDishId(order.getId(), orderItemDTO.getDishId());
        if (existingItem != null) {
            // 如果已存在，增加数量
            existingItem.setQuantity(existingItem.getQuantity() + orderItemDTO.getQuantity());
            orderItemMapper.updateById(existingItem);
            return convertToOrderItemDTO(existingItem);
        } else {
            // 如果不存在，添加新的订单项
            Dish dish = dishMapper.selectById(orderItemDTO.getDishId());
            if (dish == null) {
                throw new IllegalArgumentException("菜品不存在");
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setId(IdWorker.getIdStr());
            orderItem.setOrderId(order.getId());
            orderItem.setDishId(dish.getId());
            orderItem.setQuantity(orderItemDTO.getQuantity());
            orderItem.setPrice(dish.getPrice());
            orderItemMapper.insert(orderItem);

            // 更新订单总价
            updateOrderTotalPrice(order.getId());

            return convertToOrderItemDTO(orderItem);
        }
    }

    @Override
    @Transactional
    public OrderItemDTO updateOrderItem(String id, OrderItemDTO orderItemDTO) {
        OrderItem orderItem = orderItemMapper.selectById(id);
        if (orderItem == null) {
            throw new IllegalArgumentException("订单项不存在");
        }

        orderItem.setQuantity(orderItemDTO.getQuantity());
        orderItemMapper.updateById(orderItem);

        // 更新订单总价
        updateOrderTotalPrice(orderItem.getOrderId());

        return convertToOrderItemDTO(orderItem);
    }

    @Override
    @Transactional
    public void deleteOrderItem(String id) {
        OrderItem orderItem = orderItemMapper.selectById(id);
        if (orderItem == null) {
            throw new IllegalArgumentException("订单项不存在");
        }

        String orderId = orderItem.getOrderId();
        orderItemMapper.deleteById(id);

        // 更新订单总价
        updateOrderTotalPrice(orderId);
    }

    @Override
    @Transactional
    public void deleteOrderItems(List<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }

        // 找到第一个订单项，获取订单ID
        OrderItem firstItem = orderItemMapper.selectById(ids.get(0));
        if (firstItem == null) {
            throw new IllegalArgumentException("订单项不存在");
        }

        String orderId = firstItem.getOrderId();

        // 批量删除订单项
        orderItemMapper.deleteBatchIds(ids);

        // 更新订单总价
        updateOrderTotalPrice(orderId);
    }

    @Override
    @Transactional
    public OrderDTO submitOrder() {
        Order order = orderMapper.selectCurrentOrder();
        if (order == null) {
            throw new IllegalArgumentException("没有待处理的订单");
        }

        // 检查订单是否有菜品
        List<OrderItemDTO> items = orderItemMapper.selectOrderItemsByOrderId(order.getId());
        if (items.isEmpty()) {
            throw new IllegalArgumentException("订单为空，无法提交");
        }

        // 更新订单状态为已完成
        order.setStatus("completed");
        orderMapper.updateById(order);

        return convertToDTO(order);
    }

    private Order createNewOrder() {
        Order order = new Order();
        order.setId(IdWorker.getIdStr());
        order.setTotalPrice(0.0);
        order.setStatus("pending");
        orderMapper.insert(order);
        return order;
    }

    private void updateOrderTotalPrice(String orderId) {
        List<OrderItem> items = orderItemMapper.selectList(
                new LambdaQueryWrapper<OrderItem>()
                        .eq(OrderItem::getOrderId, orderId));

        double totalPrice = items.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();

        Order order = orderMapper.selectById(orderId);
        order.setTotalPrice(totalPrice);
        orderMapper.updateById(order);
    }

    private OrderDTO convertToDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setTotalPrice(order.getTotalPrice());
        dto.setStatus(order.getStatus());
        dto.setCreatedAt(order.getCreatedAt());

        List<OrderItemDTO> items = orderItemMapper.selectOrderItemsByOrderId(order.getId());
        dto.setItems(items);

        return dto;
    }

    private OrderItemDTO convertToOrderItemDTO(OrderItem orderItem) {
        OrderItemDTO dto = new OrderItemDTO();
        dto.setId(orderItem.getId());
        dto.setDishId(orderItem.getDishId());

        // 获取菜品信息
        Dish dish = dishMapper.selectById(orderItem.getDishId());
        if (dish != null) {
            dto.setName(dish.getName());
            dto.setPrice(dish.getPrice());
            dto.setImage(dish.getImage());
        }

        dto.setQuantity(orderItem.getQuantity());
        return dto;
    }

    @Override
    public Object getOrderPage(Integer pageNum, Integer pageSize, String orderNo, String status, String createTime) {
        List<Order> orders = orderMapper.selectOrderPage(pageNum, pageSize, orderNo, status, createTime);
        int total = orderMapper.selectOrderCount(orderNo, status, createTime);

        List<OrderDTO> orderDTOs = orders.stream().map(this::convertToDTO).collect(java.util.stream.Collectors.toList());

        // 计算菜品数量
        orderDTOs.forEach(dto -> {
            dto.setOrderNo(dto.getId()); // 暂时使用ID作为订单编号
            dto.setItemCount(dto.getItems().size());
        });

        // 创建分页数据对象
        com.youlai.boot.core.web.PageResult.PageData<OrderDTO> pageData = new com.youlai.boot.core.web.PageResult.PageData<>();
        pageData.setList(orderDTOs);
        pageData.setTotal(total);

        // 创建分页结果对象
        com.youlai.boot.core.web.PageResult<OrderDTO> result = new com.youlai.boot.core.web.PageResult<>();
        result.setCode(com.youlai.boot.core.web.ResultCode.SUCCESS.getCode());
        result.setMsg(com.youlai.boot.core.web.ResultCode.SUCCESS.getMsg());
        result.setData(pageData);

        return result;
    }

    @Override
    public OrderDTO getOrderById(String id) {
        Order order = orderMapper.selectOrderById(id);
        if (order == null) {
            throw new IllegalArgumentException("订单不存在");
        }
        OrderDTO dto = convertToDTO(order);
        dto.setOrderNo(dto.getId()); // 暂时使用ID作为订单编号
        dto.setItemCount(dto.getItems().size());
        return dto;
    }

    @Override
    @Transactional
    public void deleteOrders(String ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }

        String[] orderIds = ids.split(",");
        for (String orderId : orderIds) {
            // 删除订单项
            orderItemMapper.delete(
                    new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<OrderItem>()
                            .eq(OrderItem::getOrderId, orderId)
            );

            // 删除订单
            orderMapper.deleteById(orderId);
        }
    }

    @Override
    public void exportOrders(jakarta.servlet.http.HttpServletResponse response, String orderNo, String status, String createTime) {
        // 这里实现导出逻辑，暂时返回成功
        // 实际项目中需要使用 EasyExcel 等库导出 Excel
        try {
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setHeader("Content-Disposition", "attachment; filename=orders.xlsx");
            response.getOutputStream().write("Export successful".getBytes());
            response.getOutputStream().flush();
        } catch (Exception e) {
            throw new RuntimeException("导出失败", e);
        }
    }
}
