package com.mining.koscheithedeathless.organizationtype.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "organization_types")
public class OrganizationType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long organizationTypeId;

    @Column(nullable = false, unique = true, length = 50)
    private String organizationTypeCode;

    @Column(nullable = false)
    private String organizationTypeName;
}
