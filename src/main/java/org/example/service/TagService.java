package org.example.service;

import org.example.dto.TagDTO;

import java.util.List;
import java.util.Optional;

public interface TagService {
    TagDTO create(TagDTO d);

    Optional<TagDTO> get(Long id);

    List<TagDTO> list();

    Optional<TagDTO> update(Long id, TagDTO d);

    void delete(Long id);
}
