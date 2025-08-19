package com.Ecmrs_Project.mapper;

import com.Ecmrs_Project.dto.OrderDto;
import com.Ecmrs_Project.dto.OrderItemDto;
import com.Ecmrs_Project.model.Order;
import com.Ecmrs_Project.model.OrderItem;
import org.mapstruct.*;

import java.util.*;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "orderItems", source = "items")
    OrderDto toDto(Order order);

    @Mapping(target = "user.id", source = "userId")
    @Mapping(target = "items", source = "orderItems")
    Order toEntity(OrderDto orderDto);

    List<OrderDto> toDtos(List<Order> orders);

    List<Order> toEntities(List<OrderDto> orderDtos);

    @Mapping(target = "productId", source = "product.id")
    OrderItemDto toOrderItemDtos(OrderItem orderItem);

    @Mapping(target = "product.id", source = "productId")
    OrderItem toOrderItemEntity(OrderItemDto orderItemDto);

    List<OrderItemDto> toOrderItemDtos(List<OrderItem> orderItems);

    List<OrderItem> toOrderItemEntities(List<OrderItemDto> orderItemDtos);


}
