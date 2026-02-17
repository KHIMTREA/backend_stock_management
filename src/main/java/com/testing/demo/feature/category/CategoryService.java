package com.testing.demo.feature.category;


import com.testing.demo.feature.category.dto.CategoryRequest;
import com.testing.demo.feature.category.dto.CategoryRequestUpdate;
import com.testing.demo.feature.category.dto.CategoryResponse;
import org.springframework.data.domain.Page;

public interface CategoryService {
    void createCategory(CategoryRequest categoryRequest);
    Page<CategoryResponse> getAllCategories(int pageNumber, int pageSize);
    CategoryResponse getCategoryByUuid(String uuid);
    CategoryResponse updateByCategoryUuid(String uuid, CategoryRequestUpdate categoryRequestUpdate);
    void deleteByCategoryUuid (String uuid);



}
