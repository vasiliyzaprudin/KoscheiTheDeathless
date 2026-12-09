package com.mining.koscheithedeathless.user.dto;

import com.mining.koscheithedeathless.organization.model.Organization;
import com.mining.koscheithedeathless.role.model.Role;
import com.mining.koscheithedeathless.user.model.User;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {
    private final Long userId;
    private final String username;
    private final String name;
    private final String surname;
    private final String patronymic;
    private final String userEmail;
    private final String organizationName;
    private final Long organizationId;
    private final Long roleId;
    private final String roleName;
    private final boolean enabled;

    public UserResponse(User user) {
        this.userId = user.getUserId();
        this.username = user.getUsername();
        this.name = user.getName();
        this.surname = user.getSurname();
        this.patronymic = user.getPatronymic();
        this.userEmail = user.getUserEmail();

        Organization org = user.getOrganization();
        this.organizationName = org != null ? org.getOrganizationName() : "Без организации";
        this.organizationId = org != null ? org.getOrganizationId() : null;

        Role role = user.getRole();
        this.roleId = role != null ? role.getRoleId() : null;
        this.roleName = role != null ? role.getRoleName() : null;

        this.enabled = user.isEnabled();
    }
}