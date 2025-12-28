package org.example.service;

import org.example.dao.Course;
import org.example.dao.Module;
import org.example.dto.ModuleDTO;
import org.example.exceptions.EntityNotFoundException;
import org.example.repository.CourseRepository;
import org.example.repository.ModuleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
class ModuleServiceImpl implements ModuleService {
    private final ModuleRepository repo;
    private final CourseRepository courseRepo;

    ModuleServiceImpl(ModuleRepository repo, CourseRepository courseRepo) {
        this.repo = repo;
        this.courseRepo = courseRepo;
    }

    @Transactional
    public ModuleDTO create(ModuleDTO d) {
        Module m = new Module();
        m.setTitle(d.title);
        m.setOrderIndex(d.orderIndex);
        m.setDescription(d.description);
        if (d.courseId != null) {
            Course c = courseRepo.findById(d.courseId).orElseThrow(
                    () -> new EntityNotFoundException("Course with id " + d.courseId + " not found")
            );
            m.setCourse(c);
        }
        repo.save(m);
        return ModuleDTO.from(m);
    }

    public Optional<ModuleDTO> get(Long id) {
        return repo.findById(id).map(ModuleDTO::from);
    }

    public List<ModuleDTO> list() {
        return repo.findAll().stream().map(ModuleDTO::from).collect(Collectors.toList());
    }

    @Transactional
    public Optional<ModuleDTO> update(Long id, ModuleDTO d) {
        return repo.findById(id).map(m -> {
            if (d.title != null) m.setTitle(d.title);
            if (d.orderIndex != null) m.setOrderIndex(d.orderIndex);
            if (d.description != null) m.setDescription(d.description);
            if (d.courseId != null) {
                Course c = courseRepo.findById(d.courseId).orElseThrow(
                        () -> new EntityNotFoundException("Course with id " + d.courseId + " not found")
                );
                m.setCourse(c);
            }
            repo.save(m);
            return ModuleDTO.from(m);
        });
    }

    @Transactional
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
