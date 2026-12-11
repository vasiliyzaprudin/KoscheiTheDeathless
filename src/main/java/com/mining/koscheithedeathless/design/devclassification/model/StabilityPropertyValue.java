package com.mining.koscheithedeathless.design.devclassification.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

//Справочник значений свойств устойчивости горного массива

@Getter
@Setter
@Entity
@Table(
        name = "stability_property_values",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_spv_property_value",
                columnNames = {"property_stability_id", "stability_property_value_name_en"}
        )
)
public class StabilityPropertyValue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stabilityPropertyValueId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_stability_id", nullable = false)
    private StabilityProperty stabilityPropertyId;

    @Column(name = "stability_property_value_name_en", nullable = true)
    private String stabilityPropertyValueNameEn;

    @Column(name = "stability_property_value_name_ru", nullable = false)
    private String stabilityPropertyValueNameRu;

    @Column(name = "stability_property_value_description", nullable = true)
    private String stabilityPropertyValueDescription;
}