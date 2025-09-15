package org.example.api.models.getplayer;

public class GetPlayerResponse {
    private Long id;
    private String login;
    private String password;
    private String gender;
    private Integer age;
    private String role;
    private String screenName;

    public GetPlayerResponse(Long id, String login, String password, String gender, Integer age, String role, String screenName) {
        this.id = id;
        this.login = login;
        this.password = password;
        this.gender = gender;
        this.age = age;
        this.role = role;
        this.screenName = screenName;
    }

    public GetPlayerResponse() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getScreenName() {
        return screenName;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }
}
