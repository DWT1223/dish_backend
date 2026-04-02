package com.youlai.boot.dish.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.youlai.boot.dish.model.entity.Dish;
import com.youlai.boot.dish.model.query.DishQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface DishMapper extends BaseMapper<Dish> {

    List<Dish> selectDishes(@Param("query") DishQuery query);

    Dish selectDishById(@Param("id") String id);
}
