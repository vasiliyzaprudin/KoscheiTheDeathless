package com.mining.koscheithedeathless.design.devclassification;

import com.mining.koscheithedeathless.organization.model.Organization;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "geological_stability_class_mines")
public class GeologicalStabilityClassMine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long geologicalStabilityClassMineId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "geological_stability_class_id", nullable = false)
    private GeologicalStabilityClass geologicalStabilityClass;

    @Column(nullable = false, length = 50)
    private String geologicalStabilityClassMineCode;
}