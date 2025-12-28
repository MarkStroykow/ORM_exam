package org.example.service;

import org.example.dao.Lesson;
import org.example.dto.LessonDTO;
import org.example.dao.Module;
import org.example.exceptions.EntityNotFoundException;
import org.example.repository.LessonRepository;
import org.example.repository.ModuleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class LessonServiceImpl implements LessonService {
    private final LessonRepository repo;
    private final ModuleRepository moduleRepo;

    LessonServiceImpl(LessonRepository repo, ModuleRepository moduleRepo) {
        this.repo = repo;
        this.moduleRepo = moduleRepo;
    }

    @Transactional
    public LessonDTO create(LessonDTO d) {
        Lesson l = new Lesson();
        l.setTitle(d.title);
        l.setContent(d.content);
        l.setVideoURL(d.videoURL);
        if (d.moduleId != null) {
            Module m = moduleRepo.findById(d.moduleId).orElseThrow(
                    () -> new EntityNotFoundException("MOdule with id " + d.moduleId + " not found")
            );
            l.setModule(m);
        }
        repo.save(l);
        return LessonDTO.from(l);
    }

    public Optional<LessonDTO> get(Long id) {
        return repo.findById(id).map(LessonDTO::from);
    }

    public List<LessonDTO> list() {
        return repo.findAll().stream().map(LessonDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<LessonDTO> update(Long id, LessonDTO d) {
        return repo.findById(id).map(l -> {
            if (d.title != null) l.setTitle(d.title);
            if (d.content != null) l.setContent(d.content);
            if (d.videoURL != null) l.setVideoURL(d.videoURL);
            if (d.moduleId != null) {
                Module m = moduleRepo.findById(d.moduleId).orElseThrow(
                        () -> new EntityNotFoundException("Module with id " + d.moduleId + " not found")
                );
                l.setModule(m);
            }
            repo.save(l);
            return LessonDTO.from(l);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
