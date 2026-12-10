package com.mining.koscheithedeathless.design.devclassification.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

//Справочник значений свойств устойчивости горного массива

@Getter
@Setter
@Entity
@Table(name = "stability_property_values")
public class StabilityPropertyValue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stabilityPropertyValueId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "property_stability_id", nullable = false)
    private StabilityProperty stabilityPropertyId;

    @Column(nullable = true)
    private String stabilityPropertyValueNameEn;

    @Column(nullable = false)
    private String stabilityPropertyValueNameRu;

    @Column(nullable = true)
    private String stabilityPropertyValueDescription;
}