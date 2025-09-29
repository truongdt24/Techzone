package vn.com.techzone.model.dto;

import lombok.Data;

@Data
public class AccountDTO {
	private String username;
    private String password;
    private String fullname;
    private String email;
    private String phone;
    private RoleDTO roles;
}
