package nl.wc.userservice.model;

public class UserDto {
    private String username;
    private String token;
    private boolean isAdmin;

    public UserDto() {
    }

    public UserDto(String username, String token, boolean isAdmin) {
        setUsername(username);
        setToken(token);
        setAdmin(isAdmin);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }
}
