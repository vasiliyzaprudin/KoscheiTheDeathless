package com.mining.koscheithedeathless.role.model;

import com.mining.koscheithedeathless.organizationtype.model.OrganizationType;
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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_type_id", nullable = false)
    private OrganizationType organizationType;

    @Column(nullable = false, unique = true, length = 50)
    private String roleCode;

    @Column(nullable = false, length = 100)
    private String roleName;

    public boolean isHoldingRole() {
        return "ADMIN".equals(this.roleCode) ||
                "HOLDING_ANALYST".equals(this.roleCode) ||
                "VIEWER".equals(this.roleCode);
    }
}