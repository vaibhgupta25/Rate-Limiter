package factory;

import Enums.UserType;
import model.User;

import java.util.UUID;

public class UserFactory {
    public User createUser(String name, UserType userType) {
        String id = UUID.randomUUID().toString();
        return new User(id, name, userType);
    }
}
