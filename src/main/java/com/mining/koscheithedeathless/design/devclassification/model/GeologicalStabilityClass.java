package com.mining.koscheithedeathless.design.devclassification.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

//Справочник геологических классов устойчивости горного массива

@Getter
@Setter
@Entity
@Table(name = "geological_stability_classes")
public class GeologicalStabilityClass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long geologicalStabilityClassId;

    @Column(nullable = false, unique = true, length = 10)
    private String geologicalStabilityClassCodeEn;

    @Column(nullable = false, unique = true, length = 10)
    private String geologicalStabilityClassCodeRu;

    @Column(nullable = false, unique = true, length = 250)
    private String geologicalStabilityClassCodeDescription;
}