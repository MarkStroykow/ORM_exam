package org.example.dto;

import org.example.dao.User;

public class CreateUserDTO {

    public String name;

    public String email;

    public String role;

    public static CreateUserDTO from(User u) {
        CreateUserDTO d = new CreateUserDTO();
        d.name = u.getName();
        d.email = u.getEmail();
        d.role = u.getRole();
        return d;
    }
}
