package com.mining.koscheithedeathless.design.devclassification.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

//Таблица значений свойств классов устойчивости рудников

@Getter
@Setter
@Entity
@Table(name = "mine_property_stability_values")
public class MinePropertyStabilityValues {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long minePropertyStabilityValueId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "geological_stability_class_mine_id", nullable = false)
    private MineGeologicalStabilityClass mineGeologicalStabilityClassId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_stability_id", nullable = false)
    private StabilityProperty propertyStabilityId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_stability_value_id")
    private StabilityPropertyValue propertyStabilityValueId;
}