package service;

import model.User;


public interface AuthService {
    User login(String email, String password);
    void logout(String email);
}
