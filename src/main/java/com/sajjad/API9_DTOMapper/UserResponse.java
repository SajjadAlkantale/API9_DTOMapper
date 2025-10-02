package com.sajjad.API9_DTOMapper;

public class UserResponse {

    private Long id;
    private String name;
    private String email;

    public UserResponse() {

    }

    public UserResponse(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;

    }

    public void setname(String name) {
        this.name = name;
    }

    public String getEmail() {

        return email;
    }

    public void setemail(String email) {
        this.email = email;
    }

}
