package com.youlai.boot.dish.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.youlai.boot.dish.mapper.DishMapper;
import com.youlai.boot.dish.model.dto.DishDTO;
import com.youlai.boot.dish.model.entity.Dish;
import com.youlai.boot.dish.model.query.DishQuery;
import com.youlai.boot.dish.service.DishService;
import cn.hutool.json.JSONUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DishServiceImpl implements DishService {

    private final DishMapper dishMapper;

    @Override
    public List<DishDTO> getDishes(DishQuery query) {
        List<Dish> dishes = dishMapper.selectDishes(query);
        return dishes.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public DishDTO getDishById(String id) {
        Dish dish = dishMapper.selectDishById(id);
        return convertToDTO(dish);
    }

    @Override
    public DishDTO addDish(DishDTO dishDTO) {
        Dish dish = convertToEntity(dishDTO);
        dish.setId(IdWorker.getIdStr());
        dishMapper.insert(dish);
        return convertToDTO(dish);
    }

    @Override
    public DishDTO updateDish(String id, DishDTO dishDTO) {
        Dish dish = convertToEntity(dishDTO);
        dish.setId(id);
        dishMapper.updateById(dish);
        return convertToDTO(dish);
    }

    @Override
    public void deleteDish(String id) {
        dishMapper.deleteById(id);
    }

    @Override
    public void deleteDishes(List<String> ids) {
        dishMapper.deleteBatchIds(ids);
    }

    private DishDTO convertToDTO(Dish dish) {
        DishDTO dto = new DishDTO();
        dto.setId(dish.getId());
        dto.setName(dish.getName());
        dto.setPrice(dish.getPrice());
        dto.setCategory(dish.getCategory());
        dto.setDescription(dish.getDescription());
        dto.setImage(dish.getImage());

        // 将JSON字符串转换为List<String>
        if (dish.getIngredients() != null) {
            dto.setIngredients(JSONUtil.toList(dish.getIngredients(), String.class));
        }

        return dto;
    }

    private Dish convertToEntity(DishDTO dto) {
        Dish dish = new Dish();
        dish.setId(dto.getId());
        dish.setName(dto.getName());
        dish.setPrice(dto.getPrice());
        dish.setCategory(dto.getCategory());
        dish.setDescription(dto.getDescription());
        dish.setImage(dto.getImage());

        // 将List<String>转换为JSON字符串
        if (dto.getIngredients() != null) {
            dish.setIngredients(JSONUtil.toJsonStr(dto.getIngredients()));
        }

        return dish;
    }
}
