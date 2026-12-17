package kh.edu.istad.rest_api.mapper;

import kh.edu.istad.rest_api.dto.UserCreateRequest;
import kh.edu.istad.rest_api.dto.UserResponse;
import kh.edu.istad.rest_api.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse mapUserToUserResponse(User user);
    User mapUserCreateRequestToUser(UserCreateRequest request);
}


