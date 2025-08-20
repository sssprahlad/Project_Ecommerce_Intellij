package com.Ecmrs_Project.mapper;

import com.Ecmrs_Project.dto.CommentDto;
import com.Ecmrs_Project.dto.ProductDto;
import com.Ecmrs_Project.model.Comment;
import com.Ecmrs_Project.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

//@Mapper(componentModel = "spring")
//public interface ProductMapper {
//
//    @Mapping(target = "image", source = "image")
//    ProductDto toDto(Product product);
//
//    @Mapping(target = "image", source = "image")
//    Product toEntity(ProductDto productDto);
//
//    @Mapping(target = "userId", source = "user.id")
//    CommentDto toDto(Comment comment);
//
//    @Mapping(target = "user.id", source = "userId")
//    @Mapping(target = "product", ignore = true)
//    Comment toEntity(CommentDto commentDto);
//}



@Mapper(componentModel = "spring")
public interface ProductMapper {
  //  @Mapping(target = "image", source = "image") //add mapping
    ProductDto toDto(Product product);

 //   @Mapping(target = "image", source = "image") //add mapping
    Product toEntity(ProductDto productDto);

    @Mapping(target = "userId",source = "user.id")
    CommentDto toDto(Comment comment);
    @Mapping(target = "user.id", source = "userId")
    @Mapping(target = "product", ignore = true)
    Comment toEntity(CommentDto commentDto);
}


