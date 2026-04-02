package com.youlai.boot.dish.controller;

import com.youlai.boot.core.web.Result;
import com.youlai.boot.dish.model.dto.OrderDTO;
import com.youlai.boot.dish.model.dto.OrderItemDTO;
import com.youlai.boot.dish.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/current")
    public Result<OrderDTO> getCurrentOrder() {
        return Result.success(orderService.getCurrentOrder());
    }

    @PostMapping("/current/items")
    public Result<OrderItemDTO> addOrderItem(@RequestBody OrderItemDTO orderItemDTO) {
        return Result.success(orderService.addOrderItem(orderItemDTO));
    }

    @PutMapping("/current/items/{id}")
    public Result<OrderItemDTO> updateOrderItem(@PathVariable String id, @RequestBody OrderItemDTO orderItemDTO) {
        return Result.success(orderService.updateOrderItem(id, orderItemDTO));
    }

    @DeleteMapping("/current/items/{id}")
    public Result<Void> deleteOrderItem(@PathVariable String id) {
        orderService.deleteOrderItem(id);
        return Result.success();
    }

    @DeleteMapping("/current/items/batch")
    public Result<Void> deleteOrderItems(@RequestBody List<String> ids) {
        orderService.deleteOrderItems(ids);
        return Result.success();
    }

    @PostMapping("/current/submit")
    public Result<OrderDTO> submitOrder() {
        return Result.success(orderService.submitOrder());
    }

    // 已提交订单相关接口
    @GetMapping
    public Result<?> getOrders(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String orderNo,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String createTime
    ) {
        return Result.success(orderService.getOrderPage(pageNum, pageSize, orderNo, status, createTime));
    }

    @GetMapping("/{id}")
    public Result<OrderDTO> getOrderById(@PathVariable String id) {
        return Result.success(orderService.getOrderById(id));
    }

    @DeleteMapping
    public Result<Void> deleteOrders(@RequestParam String ids) {
        orderService.deleteOrders(ids);
        return Result.success();
    }

    @GetMapping("/export")
    public void exportOrders(
            HttpServletResponse response,
            @RequestParam(required = false) String orderNo,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String createTime
    ) {
        orderService.exportOrders(response, orderNo, status, createTime);
    }
}
