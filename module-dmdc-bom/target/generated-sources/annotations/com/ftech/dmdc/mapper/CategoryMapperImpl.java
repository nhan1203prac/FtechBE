package com.ftech.dmdc.mapper;

import com.ftech.dmdc.dto.response.CategoryResponse;
import com.ftech.dmdc.entity.Category;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-09T19:42:44+0700",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public Category toEntity(CategoryResponse arg0) {
        if ( arg0 == null ) {
            return null;
        }

        Category.CategoryBuilder category = Category.builder();

        return category.build();
    }

    @Override
    public CategoryResponse toDto(Category arg0) {
        if ( arg0 == null ) {
            return null;
        }

        CategoryResponse categoryResponse = new CategoryResponse();

        return categoryResponse;
    }
}
