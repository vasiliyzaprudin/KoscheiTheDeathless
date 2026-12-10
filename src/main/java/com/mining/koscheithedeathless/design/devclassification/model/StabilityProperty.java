package com.mining.koscheithedeathless.design.devclassification.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

//Справочник свойств устойчивости горного массива

@Getter
@Setter
@Entity
@Table(name = "stability_properties")
public class StabilityProperty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stabilityPropertyId;

    @Column(nullable = false, unique = true)
    private String stabilityPropertyNameEn;

    @Column(nullable = false, unique = true)
    private String stabilityPropertyNameRu;

    @Column(nullable = false, unique = true)
    private String stabilityPropertyDescription;
}