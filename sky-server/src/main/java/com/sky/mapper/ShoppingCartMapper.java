package com.sky.mapper;

import com.sky.entity.ShoppingCart;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ShoppingCartMapper {
   // 查询购物车
   List<ShoppingCart> list(ShoppingCart shoppingCart);
   // 插入购物车
   @Insert("insert into shopping_cart (user_id, dish_id, setmeal_id, name, image, amount, number, create_time, dish_flavor) " +
           "values (#{userId}, #{dishId}, #{setmealId}, #{name}, #{image}, #{amount}, #{number}, #{createTime}, #{dishFlavor})")
   void insert(ShoppingCart shoppingCart);
   // 更新购物车
   @Update("update shopping_cart set number = #{number}  where id = #{id}")
   void update(ShoppingCart existShoppingCart);

   @Delete("delete from shopping_cart where id = #{id}")
   void delete(ShoppingCart shoppingCart);
   @Delete("delete from shopping_cart where user_id = #{userId}")
   void clean(Long userId);
}
