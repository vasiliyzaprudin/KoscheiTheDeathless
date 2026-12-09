package com.mining.koscheithedeathless.design.devclassification;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "property_stabilities")
public class PropertyStability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long propertyStabilityId;

    @Column(nullable = false, unique = true)
    private String propertyStabilityName;
    private String unit;
    private String dataType;

    @Column
    private String propertyStabilityNameRu;
}