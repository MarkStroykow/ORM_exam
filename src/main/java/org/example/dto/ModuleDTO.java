package org.example.dto;

import org.example.dao.Module;

public class ModuleDTO {
    public Long id;
    public String title;
    public Integer orderIndex;
    public String description;
    public Long courseId;

    public static ModuleDTO from(Module m) {
        ModuleDTO d = new ModuleDTO();
        d.id = m.getId();
        d.title = m.getTitle();
        d.orderIndex = m.getOrderIndex();
        d.description = m.getDescription();
        d.courseId = m.getCourse() != null ? m.getCourse().getId() : null;
        return d;
    }
}
