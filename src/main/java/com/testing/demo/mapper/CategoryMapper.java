package com.testing.demo.mapper;


import com.testing.demo.domain.Category;
import com.testing.demo.feature.category.dto.CategoryRequest;
import com.testing.demo.feature.category.dto.CategoryRequestUpdate;
import com.testing.demo.feature.category.dto.CategoryResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;


@Mapper(componentModel = "spring")
public interface CategoryMapper {
    Category fromCategotyRequest(CategoryRequest categoryRequest);
    CategoryResponse toCategoryResponse(Category category);
    @BeanMapping(nullValuePropertyMappingStrategy= NullValuePropertyMappingStrategy.IGNORE)
    void updateCategoryRequest(@MappingTarget Category category, CategoryRequestUpdate categoryRequestUpdate);
}
