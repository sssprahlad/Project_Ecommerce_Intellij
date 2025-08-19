package com.Ecmrs_Project.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDateTime;
import com.Ecmrs_Project.model.Order;
import java.util.*;

@Data
public class OrderDto {
    private Long id;

    private Long userId;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    private Order.OrderStatus status;

    private LocalDateTime createdAt;

    private List<OrderItemDto> orderItems;


}
