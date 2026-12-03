
package kh.edu.istad.rest_api.service.impl;

import kh.edu.istad.rest_api.Mapper.UserMapper;
import kh.edu.istad.rest_api.dto.CreateUserRequest;
import kh.edu.istad.rest_api.dto.UserResponse;
import kh.edu.istad.rest_api.model.User;
import kh.edu.istad.rest_api.repository.UserRepository;
import kh.edu.istad.rest_api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        return userRepository.findAll(pageable)
                .map(userMapper::mapUsertoUserResponse);
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUsertoUserResponse)
                .toList();
    }

    @Override
    public UserResponse getById(UUID id) {
        return userRepository.
                findById(id)
                .map(userMapper::mapUsertoUserResponse)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,"User Not Found!"
                ));
    }

    @Override
    public User create(CreateUserRequest request) {
        User user = new User();
        user.setName(request.name());
        user.setUsername(request.username());
        user.setPassword(request.password());
        return null;
    }

    @Override
    public void deleteById(UUID id) {
        userRepository.deleteById(id);
    }
}
