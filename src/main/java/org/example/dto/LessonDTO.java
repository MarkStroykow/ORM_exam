package org.example.dto;

import org.example.dao.Lesson;

public class LessonDTO {
    public Long id;
    public String title;
    public String content;
    public String videoURL;
    public Long moduleId;

    public static LessonDTO from(Lesson l) {
        LessonDTO d = new LessonDTO();
        d.id = l.getId();
        d.title = l.getTitle();
        d.content = l.getContent();
        d.videoURL = l.getVideoURL();
        d.moduleId = l.getModule() != null ? l.getModule().getId() : null;
        return d;
    }
}
