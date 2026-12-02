package com.mining.koscheithedeathless.user.dto;

import com.mining.koscheithedeathless.role.Role;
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
    private final String mineName;
    private final Long mineId;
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

        this.mineName = user.getMine() != null ? user.getMine().getMineName() : "Управляющая компания";
        this.mineId = user.getMine() != null ? user.getMine().getMineId() : null;

        // Основная роль (первая в наборе) — и для формы, и для таблицы
        Role mainRole = user.getRoles().stream()
                .findFirst()
                .orElse(null);
        this.roleId   = mainRole != null ? mainRole.getRoleId()   : null;
        this.roleName = mainRole != null ? mainRole.getRoleName() : null;

        this.enabled = user.isEnabled();
    }
}