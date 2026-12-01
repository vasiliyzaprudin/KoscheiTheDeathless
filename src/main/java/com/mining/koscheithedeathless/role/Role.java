package com.mining.koscheithedeathless.role;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "roles")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long roleId;

    // Технический код для Java (например, "ADMIN")
    @Column(nullable = false, unique = true, length = 50)
    private String roleCode;

    // Русское название для интерфейса (например, "Администратор")
    @Column(nullable = false, length = 100)
    private String roleName;

    // МЕТОД ПРОВЕРКИ: Может ли эта роль быть без рудника?
    public boolean isHoldingRole() {
        return "ADMIN".equals(this.roleCode) ||
                "HOLDING_ANALYST".equals(this.roleCode) ||
                "VIEWER".equals(this.roleCode);
    }
}