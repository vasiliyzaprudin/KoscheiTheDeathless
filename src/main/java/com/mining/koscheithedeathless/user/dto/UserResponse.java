package com.mining.koscheithedeathless.user.dto;

import com.mining.koscheithedeathless.role.Role;
import com.mining.koscheithedeathless.user.User;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;
import java.util.stream.Collectors;

@Getter
@Setter
public class UserResponse {
    private final Long id;
    private final String username;
    private final String name;
    private final String familiya;
    private final String otchestvo;
    private final String email;
    private final String mineName;
    private final Long mineId;          // для выбора рудника в форме
    private final Long roleId;          // id основной роли для выбора в форме
    private final Set<String> roleTitles; // для отображения бейджей в таблице
    private final boolean enabled;

    public UserResponse(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.name = user.getName();
        this.familiya = user.getFamiliya();
        this.otchestvo = user.getOtchestvo();
        this.email = user.getEmail();

        this.mineName = user.getMine() != null ? user.getMine().getMineName() : "Управляющая компания";
        this.mineId = user.getMine() != null ? user.getMine().getMineId() : null;

        // id основной роли (первой в наборе) — для выбора в форме
        this.roleId = user.getRoles().stream()
                .findFirst()
                .map(Role::getRoleId)
                .orElse(null);

        this.roleTitles = user.getRoles().stream()
                .map(Role::getRoleName)
                .collect(Collectors.toSet());

        this.enabled = user.isEnabled();
    }
}