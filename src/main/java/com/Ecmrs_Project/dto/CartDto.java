package com.Ecmrs_Project.dto;


import lombok.Data;
import java.util.*;

@Data
public class CartDto {

    private Long id;

    private Long userId;

    private List<CartItemDto> items;

}
