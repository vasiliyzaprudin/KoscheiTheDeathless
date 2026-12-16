package com.mining.koscheithedeathless.design.devsupport.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

// Таблица значений параметров крепи рудников

@Getter
@Setter
@Entity
@Table(
        name = "mine_support_parameter_values",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_mine_support_param_values_variety_parameter",
                columnNames = {"mine_support_variety_id", "support_parameter_id"}
        )
)
public class MineSupportParameterValue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mine_support_parameter_value_id")
    private Long mineSupportParameterValueId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "mine_support_variety_id", nullable = false)
    private MineSupportVariety mineSupportVariety;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "support_parameter_id", nullable = false)
    private SupportParameter supportParameter;

    @Column(name = "value", nullable = false, precision = 19, scale = 6)
    private BigDecimal value;
}