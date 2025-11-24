package dto;

public class MemberDTO {
    private String userId;
    private String userPw;
    private String userName;
    private String email;
    private String role;

    public MemberDTO() {}

    public MemberDTO(String userId, String userPw, String userName, String email, String role) {
        this.userId = userId;
        this.userPw = userPw;
        this.userName = userName;
        this.email = email;
        this.role = role;
    }

    public String getUserId() { return userId; }
    public String getUserPw() { return userPw; }
    public String getUserName() { return userName; }
    public String getEmail() { return email; }
    public String getRole() { return role; }

    public void setUserId(String userId) { this.userId = userId; }
    public void setUserPw(String userPw) { this.userPw = userPw; }
    public void setUserName(String userName) { this.userName = userName; }
    public void setEmail(String email) { this.email = email; }
    public void setRole(String role) { this.role = role; }
}
