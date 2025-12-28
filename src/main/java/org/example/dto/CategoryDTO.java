package org.example.dto;

import org.example.dao.Category;

public class CategoryDTO {
    public Long id;
    public String name;
    public Long courseId;

    public static CategoryDTO from(Category c) {
        CategoryDTO d = new CategoryDTO();
        d.id = c.getId();
        d.name = c.getName();
        d.courseId = c.getCourse() != null ? c.getCourse().getId() : null;
        return d;
    }
}
