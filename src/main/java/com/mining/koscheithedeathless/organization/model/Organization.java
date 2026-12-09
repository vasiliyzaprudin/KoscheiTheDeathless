package com.mining.koscheithedeathless.organization.model;

import com.mining.koscheithedeathless.organizationtype.model.OrganizationType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "organizations")
public class Organization {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long organizationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_type_id", nullable = false)
    private OrganizationType organizationType;

    @Column(nullable = false, unique = true, length = 50)
    private String organizationCode;

    @Column(nullable = false)
    private String organizationName;

    @Column(nullable = false)
    private boolean organizationEnabled = true;

    @Column(length = 500)
    private String organizationAddress;

    @Column(length = 1000)
    private String organizationDescription;
}
