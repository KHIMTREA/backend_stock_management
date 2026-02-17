package com.testing.demo.feature.category;


import com.testing.demo.feature.category.dto.CategoryRequest;
import com.testing.demo.feature.category.dto.CategoryRequestUpdate;
import com.testing.demo.feature.category.dto.CategoryResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/category")
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping()
    public void createCategory(@Valid @RequestBody CategoryRequest categoryRequest) {
        categoryService.createCategory(categoryRequest);
    }

    @GetMapping("/{uuid}")
    public CategoryResponse getCategoryByUuid(@PathVariable String uuid) {
        return categoryService.getCategoryByUuid(uuid);
    }

    @GetMapping()
    public Page<CategoryResponse> getAllCategories( @RequestParam(defaultValue = "0") int pageNumber,
                                                    @RequestParam(defaultValue = "25") int pageSize){
        return categoryService.getAllCategories(pageNumber,pageSize);
    }
    @PatchMapping("/{uuid}")
    public CategoryResponse updateByCategoryUuid(@PathVariable String uuid,@Valid @RequestBody CategoryRequestUpdate categoryRequestUpdate){
        return categoryService.updateByCategoryUuid(uuid,categoryRequestUpdate);
    }

    @DeleteMapping("/{uuid}")
    public void deleteByCategoryUuid(@PathVariable String uuid){
        categoryService.deleteByCategoryUuid(uuid);
    }

}
