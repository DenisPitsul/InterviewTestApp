package org.example.api.models.updateplayer;

public class UpdatePlayerResponse {
    private Long id;
    private Integer age;
    private String gender;
    private String login;
    private String role;
    private String screenName;

    public UpdatePlayerResponse(Long id, Integer age, String gender, String login, String role, String screenName) {
        this.id = id;
        this.age = age;
        this.gender = gender;
        this.login = login;
        this.role = role;
        this.screenName = screenName;
    }

    public UpdatePlayerResponse() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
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
