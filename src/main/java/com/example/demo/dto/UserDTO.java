package com.example.demo.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

public class UserDTO {
    private Long id;
    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "invalid email")
    @NotBlank(message = "email is required")
    private String email;

    public UserDTO() {
    }

    public UserDTO(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
    public void setId(Long id) {this.id = id;}
    public void setName(String name) {this.name = name;    }
    public void setEmail(String email) {this.email = email;}

    public Long getId() { return id;}
    public String getName() {return name;}
    public String getEmail() {return email;}
}
