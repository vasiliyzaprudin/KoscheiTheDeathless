package com.mining.koscheithedeathless.design.devsupport.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// Справочник связи разновидностей крепи с параметрами

@Getter
@Setter
@Entity
@Table(
        name = "support_varieties_parameters",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_support_varieties_parameters_pair",
                columnNames = {"support_variety_id", "support_parameter_id"}
        )
)
public class SupportVarietyParameter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "support_variety_support_parameter_id")
    private Long supportVarietySupportParameterId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "support_variety_id", nullable = false)
    private SupportVariety supportVariety;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "support_parameter_id", nullable = false)
    private SupportParameter supportParameter;
}