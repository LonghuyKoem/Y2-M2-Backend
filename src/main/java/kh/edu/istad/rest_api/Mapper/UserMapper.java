package kh.edu.istad.rest_api.Mapper;

import kh.edu.istad.rest_api.dto.UserResponse;
import kh.edu.istad.rest_api.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")

public interface UserMapper {
    UserResponse mapUsertoUserResponse(User user);
}
