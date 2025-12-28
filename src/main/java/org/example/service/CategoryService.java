package org.example.service;

import org.example.dto.CategoryDTO;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    CategoryDTO create(CategoryDTO d);

    Optional<CategoryDTO> get(Long id);

    List<CategoryDTO> list();

    Optional<CategoryDTO> update(Long id, CategoryDTO d);

    void delete(Long id);
}
