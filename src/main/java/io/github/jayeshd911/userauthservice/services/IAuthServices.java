package io.github.jayeshd911.userauthservice.services;

import io.github.jayeshd911.userauthservice.models.User;

public interface IAuthServices {

    User signup(String username, String password, String email);

    User login(String username, String password);
}
