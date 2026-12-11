package com.mining.koscheithedeathless.design.devclassification.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

//Справочник связей геологических классов устойчивости и свойств горного массива

@Getter
@Setter
@Entity
@Table(
        name = "geological_stability_classes_stability_properties",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_gscsp_class_property",
                columnNames = {"geological_stability_class_id", "property_stability_id"}
        )
)
public class GeologicalStabilityClassesStabilityProperty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long geologicalStabilityClassesStabilityPropertyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "geological_stability_class_id", nullable = false)
    private GeologicalStabilityClass geologicalStabilityClass;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_stability_id", nullable = false)
    private StabilityProperty stabilityPropertyId;

    @Column(name = "is_required", nullable = false)
    private boolean isRequired;
}