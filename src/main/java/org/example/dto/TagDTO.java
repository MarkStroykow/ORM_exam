package org.example.dto;

import org.example.dao.Tag;

public class TagDTO {
    public Long id;
    public String name;

    public static TagDTO from(Tag t) {
        TagDTO d = new TagDTO();
        d.id = t.getId();
        d.name = t.getName();
        return d;
    }
}
