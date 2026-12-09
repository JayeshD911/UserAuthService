package io.github.jayeshd911.userauthservice.models;

import io.github.jayeshd911.userauthservice.dtos.UserDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;

import java.util.List;

@Entity
public class User extends BaseModel {
    private String email;
    private String password;
    private String name;
    @ManyToMany
    private List<Role> roles;

    public UserDTO convertToUserDTO(){
        UserDTO userDto = new UserDTO();
        userDto.setId(this.getId());
        userDto.setEmail(this.email);
        userDto.setName(this.name);
        return userDto;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }
}


