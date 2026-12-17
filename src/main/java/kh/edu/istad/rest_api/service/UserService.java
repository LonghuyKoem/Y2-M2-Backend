package kh.edu.istad.rest_api.service;

import kh.edu.istad.rest_api.dto.CreateUserRequest;
import kh.edu.istad.rest_api.dto.UserCreateRequest;
import kh.edu.istad.rest_api.dto.UserResponse;
<<<<<<< Updated upstream
=======
import kh.edu.istad.rest_api.dto.UserUpdateRequest;
>>>>>>> Stashed changes
import kh.edu.istad.rest_api.model.User;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {
    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);
    List<UserResponse> getAll();
    UserResponse getById(UUID id);
    UserResponse create(UserCreateRequest request);
<<<<<<< Updated upstream
=======
    UserResponse updateById(UUID id, UserUpdateRequest update);
>>>>>>> Stashed changes
    void deleteById(UUID id);

}
