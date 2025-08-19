package com.Ecmrs_Project.mapper;


import com.Ecmrs_Project.dto.CartDto;
import com.Ecmrs_Project.dto.CartItemDto;
import com.Ecmrs_Project.model.Cart;
import com.Ecmrs_Project.model.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartMapper {

    @Mapping(target = "userId", source = "user.id")
    CartDto toDto(Cart cart);

    @Mapping(target = "user.id", source = "userId")
    Cart toEntity(CartDto cartDto);

    @Mapping(target = "productId", source = "product.id")
    CartItemDto toDto(CartItem cartItem);

    @Mapping(target = "product.id", source = "productId")
    CartItem toEntity(CartItemDto cartItemDto);


}
