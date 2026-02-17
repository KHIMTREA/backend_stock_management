package com.testing.demo.feature.category;


import com.testing.demo.domain.Category;
import com.testing.demo.feature.category.dto.CategoryRequest;
import com.testing.demo.feature.category.dto.CategoryRequestUpdate;
import com.testing.demo.feature.category.dto.CategoryResponse;
import com.testing.demo.mapper.CategoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryMapper categoryMapper;
    private final CategoryRepository categoryRepository;

    @Override
    public void createCategory(CategoryRequest categoryRequest) {
        Category category = categoryMapper.fromCategotyRequest(categoryRequest);
        category.setUuid(UUID.randomUUID().toString());
        categoryRepository.save(category);


    }

    @Override
    public Page<CategoryResponse> getAllCategories(int pageNumber, int pageSize) {
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize);
        Page<Category> categoryPage = categoryRepository.findAll(pageRequest);
        return categoryPage.map(categoryMapper::toCategoryResponse);
    }

    @Override
    public CategoryResponse getCategoryByUuid(String uuid) {
        Category category = categoryRepository.findByUuid(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("categoty %s not found", uuid)));


        return categoryMapper.toCategoryResponse(category);
    }




    @Override
    public CategoryResponse updateByCategoryUuid(String uuid, CategoryRequestUpdate categoryRequestUpdate) {
        Category category = categoryRepository.findByUuid(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("categoty %s not found", uuid)));
        categoryMapper.updateCategoryRequest(category, categoryRequestUpdate);
        categoryRepository.save(category);
        return categoryMapper.toCategoryResponse(category);
    }

    @Override
    public void deleteByCategoryUuid(String uuid) {
        Category category = categoryRepository.findByUuid(uuid).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("categoty %s not found", uuid)));
        categoryRepository.delete(category);
    }
}
