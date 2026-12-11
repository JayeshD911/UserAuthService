package io.github.jayeshd911.userauthservice.services;

import io.github.jayeshd911.userauthservice.exceptions.UserAlreadyExistException;
import io.github.jayeshd911.userauthservice.exceptions.UserNotRegisteredException;
import io.github.jayeshd911.userauthservice.models.Role;
import io.github.jayeshd911.userauthservice.models.State;
import io.github.jayeshd911.userauthservice.models.User;
import io.github.jayeshd911.userauthservice.repositories.RoleRepo;
import io.github.jayeshd911.userauthservice.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class AuthService implements IAuthServices {

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private RoleRepo roleRepo;

    @Override
    public User signup(String name, String password, String email) {

        Optional<User> optionalUser = userRepo.findByEmail(email);
        if (optionalUser.isPresent()) {
            throw new UserAlreadyExistException("User with email " + email + " already exists.");
        }
        User user = new User();
        user.setName(name);
        user.setPassword(password);
        user.setEmail(email);
        user.setCreatedAt(new Date());
        user.setLastUpdatedAt(new Date());
        user.setState(State.ACTIVE);
        userRepo.save(user);

        Role role;
        Optional<Role> optionalRole = roleRepo.findByName("DEFAULT");

        if (optionalRole.isEmpty()) {
            // Handle the case where the default role is not found
            role = new Role();
            role.setName("DEFAULT");
            role.setCreatedAt(new Date());
            role.setLastUpdatedAt(new Date());
            role.setState(State.ACTIVE);
            roleRepo.save(role);
        } else {
            role = optionalRole.get();
        }

        List<Role> roles = new ArrayList<>();
        roles.add(role);

        user.setRoles(roles);
        userRepo.save(user);
        return user;
    }

    @Override
    public User login(String username, String password) {

        Optional<User> optionalUser = userRepo.findByEmail(username);

        if (optionalUser.isEmpty()) {
            throw new UserNotRegisteredException("User with email " + username + " is not registered.");
        }

        User user = optionalUser.get();

        if (!user.getPassword().equals(password)) {
            throw new UserNotRegisteredException("Invalid password for user with email " + username + ".");
        }

        return user;
    }
}
