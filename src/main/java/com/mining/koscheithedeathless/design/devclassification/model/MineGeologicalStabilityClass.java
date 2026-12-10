package com.mining.koscheithedeathless.design.devclassification.model;

import com.mining.koscheithedeathless.organization.model.Organization;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

//Таблица классов устойчивости рудников

@Getter
@Setter
@Entity
@Table(name = "mine_geological_stability_classes")
public class MineGeologicalStabilityClass {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mineGeologicalStabilityClassId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organizationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "geological_stability_class_id", nullable = false)
    private GeologicalStabilityClass geologicalStabilityClassId;

    @Column(nullable = false, length = 50)
    private String mineGeologicalStabilityClassCode;

    @Column(nullable = false, length = 200)
    private String mineGeologicalStabilityClassDescription;

}