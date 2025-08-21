package com.center.project.mapper;
import com.center.project.dto.ProductDTO;
import com.center.project.entity.Category;
import com.center.project.entity.Product;
public class ProductMapper {
    public static ProductDTO toDTO(Product product) {
        if (product == null) return null;
        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .categoryId(product.getCategory() != null ?
                        product.getCategory().getId() : null)
                .build();
    }
    public static Product toEntity(ProductDTO dto, Category category) {
        if (dto == null) return null;
        return Product.builder()
                .id(dto.getId())
                .name(dto.getName())
                .description(dto.getDescription())
                .category(category)
                .build();
    }
}
