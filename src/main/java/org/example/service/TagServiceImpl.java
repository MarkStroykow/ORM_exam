package org.example.service;

import org.example.dao.Tag;
import org.example.dto.TagDTO;
import org.example.repository.TagRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class TagServiceImpl implements TagService {
    private final TagRepository repo;

    TagServiceImpl(TagRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public TagDTO create(TagDTO d) {
        Tag t = new Tag();
        t.setName(d.name);
        repo.save(t);
        return TagDTO.from(t);
    }

    public Optional<TagDTO> get(Long id) {
        return repo.findById(id).map(TagDTO::from);
    }

    public List<TagDTO> list() {
        return repo.findAll().stream().map(TagDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<TagDTO> update(Long id, TagDTO d) {
        return repo.findById(id).map(t -> {
            if (d.name != null) t.setName(d.name);
            repo.save(t);
            return TagDTO.from(t);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
