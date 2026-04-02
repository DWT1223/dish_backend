package com.youlai.boot.dish.controller;

import com.youlai.boot.core.web.Result;
import com.youlai.boot.dish.model.dto.DishDTO;
import com.youlai.boot.dish.model.query.DishQuery;
import com.youlai.boot.dish.service.DishService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dishes")
@RequiredArgsConstructor
public class DishController {

    private final DishService dishService;

    @GetMapping
    public Result<List<DishDTO>> getDishes(DishQuery query) {
        return Result.success(dishService.getDishes(query));
    }

    @GetMapping("/{id}")
    public Result<DishDTO> getDishById(@PathVariable String id) {
        return Result.success(dishService.getDishById(id));
    }

    @PostMapping
    public Result<DishDTO> addDish(@RequestBody DishDTO dishDTO) {
        return Result.success(dishService.addDish(dishDTO));
    }

    @PutMapping("/{id}")
    public Result<DishDTO> updateDish(@PathVariable String id, @RequestBody DishDTO dishDTO) {
        return Result.success(dishService.updateDish(id, dishDTO));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteDish(@PathVariable String id) {
        dishService.deleteDish(id);
        return Result.success();
    }

    @DeleteMapping("/batch")
    public Result<Void> deleteDishes(@RequestBody List<String> ids) {
        dishService.deleteDishes(ids);
        return Result.success();
    }
}
