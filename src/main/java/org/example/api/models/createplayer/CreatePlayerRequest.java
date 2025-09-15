package org.example.api.models.createplayer;

public class CreatePlayerRequest {
    private Integer age;
    private String editor;
    private String gender;
    private String login;
    private String password;
    private String role;
    private String screenName;

    public CreatePlayerRequest(Integer age, String editor, String gender, String login, String password, String role, String screenName) {
        this.age = age;
        this.editor = editor;
        this.gender = gender;
        this.login = login;
        this.password = password;
        this.role = role;
        this.screenName = screenName;
    }

    public CreatePlayerRequest(Integer age, String editor, String gender, String login, String role, String screenName) {
        this.age = age;
        this.editor = editor;
        this.gender = gender;
        this.login = login;
        this.role = role;
        this.screenName = screenName;
    }

    public CreatePlayerRequest() {}

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getEditor() {
        return editor;
    }

    public void setEditor(String editor) {
        this.editor = editor;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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
