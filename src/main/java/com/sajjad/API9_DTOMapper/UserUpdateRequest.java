package com.sajjad.API9_DTOMapper;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserUpdateRequest {

    @NotBlank(message = "field is required")
    @Size(min = 2, max = 100, message = "the name is reuired between 2 and 100")

    private String name;

    @Email(message = "valid email is required")
    @Size(max = 160, message = "email must be more than 160 characters")
    @NotBlank(message = "field is required")
    private String email;

    public UserUpdateRequest() {

    }

    public UserUpdateRequest(String name, String email) {
        this.email = email;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setNAme(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
