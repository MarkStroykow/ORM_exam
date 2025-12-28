package org.example.dto;

import org.example.dao.Profile;

public class ProfileDTO {
    public Long id;
    public String bio;
    public String avatarURL;
    public Long userId;

    public static ProfileDTO from(Profile p) {
        ProfileDTO d = new ProfileDTO();
        d.id = p.getId();
        d.bio = p.getBio();
        d.avatarURL = p.getAvatarURL();
        d.userId = p.getUser() != null ? p.getUser().getId() : null;
        return d;
    }
}
