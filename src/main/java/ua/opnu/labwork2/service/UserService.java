package ua.opnu.labwork2.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ua.opnu.labwork2.dto.UserCreateRequest;
import ua.opnu.labwork2.dto.UserResponse;
import ua.opnu.labwork2.exception.UserNotFoundException;
import ua.opnu.labwork2.model.Ride;
import ua.opnu.labwork2.model.User;
import ua.opnu.labwork2.repository.RideRepository;
import ua.opnu.labwork2.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RideRepository rideRepository;

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public User create(User user) {
        return userRepository.save(user);
    }

    public User createFromDto(UserCreateRequest request) {
        User user = new User();

        user.setFirstName(request.firstName);
        user.setLastName(request.lastName);
        user.setEmail(request.email);
        user.setPhone(request.phone);

        return userRepository.save(user);
    }

    // ✅ ДОДАНО
    public UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();

        response.id = user.getId();
        response.firstName = user.getFirstName();
        response.lastName = user.getLastName();
        response.email = user.getEmail();
        response.phone = user.getPhone();

        return response;
    }

    public User update(Long id, User updated) {
        User user = getById(id);

        user.setFirstName(updated.getFirstName());
        user.setLastName(updated.getLastName());
        user.setEmail(updated.getEmail());
        user.setPhone(updated.getPhone());

        return userRepository.save(user);
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    public List<Ride> getRidesByUser(Long userId) {
        return rideRepository.findByUserId(userId);
    }

    public List<User> search(String query) {
        return userRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                        query, query, query);
    }

    public long count() {
        return userRepository.count();
    }
}