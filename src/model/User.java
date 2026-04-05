package model;

import Enums.UserType;

public class User {
    private String userId;
    private String userName;
    private UserType userType;

    public String getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public UserType getUserType() {
        return userType;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setUserType(UserType userType) {
        this.userType = userType;
    }

    public User(String userId, String userName, UserType userType) {
        this.userId = userId;
        this.userName = userName;
        this.userType = userType;
    }
}
