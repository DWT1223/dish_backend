package com.youlai.boot.dish.service;

import com.youlai.boot.dish.model.dto.DishDTO;
import com.youlai.boot.dish.model.query.DishQuery;

import java.util.List;

public interface DishService {

    List<DishDTO> getDishes(DishQuery query);

    DishDTO getDishById(String id);

    DishDTO addDish(DishDTO dishDTO);

    DishDTO updateDish(String id, DishDTO dishDTO);

    void deleteDish(String id);

    void deleteDishes(List<String> ids);
}
