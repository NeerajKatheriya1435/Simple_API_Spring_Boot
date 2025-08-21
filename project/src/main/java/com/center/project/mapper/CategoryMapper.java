package com.center.project.mapper;
import com.center.project.dto.CategoryDTO;
import com.center.project.entity.Category;
import java.util.stream.Collectors;
public class CategoryMapper {
    public static CategoryDTO toDTO(Category category) {
        if (category == null) return null;
        return CategoryDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .products(category.getProducts() != null ?
                        category.getProducts().stream()
                                .map(ProductMapper::toDTO)
                                .collect(Collectors.toList()) : null)
                .build();
    }
    public static Category toEntity(CategoryDTO dto) {
        if (dto == null) return null;
        return Category.builder()
                .id(dto.getId())
                .name(dto.getName())
                .build();
    }
}
