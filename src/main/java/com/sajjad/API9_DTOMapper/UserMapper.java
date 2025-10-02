package com.sajjad.API9_DTOMapper;

import java.util.List;

public class UserMapper {

    private UserMapper() {

    }

    public static User toEntity(UserRequest req) {

        User u = new User();
        u.setNAme(req.getName());
        u.setEmail(req.getEmail());
        return u;

    }

    public static void apply(UserUpdateRequest req, User entity) {
        entity.setNAme(req.getName());
        entity.setEmail(req.getEmail());

    }

    public static UserResponse tResponse(User u) {
        return new UserResponse(u.getID(), u.getName(), u.getEmail());
    }

    public static List<UserResponse> tResponseList(List<User> users) {

        return users.stream().map(UserMapper::tResponse).toList();
    }

}
