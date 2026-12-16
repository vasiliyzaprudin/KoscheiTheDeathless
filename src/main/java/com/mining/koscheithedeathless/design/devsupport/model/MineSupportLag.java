package com.mining.koscheithedeathless.design.devsupport.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

// Таблица отставаний крепи от забоя рудников

@Getter
@Setter
@Entity
@Table(
        name = "mine_support_lags",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_mine_support_lags_type",
                columnNames = {"mine_support_type_id"}
        )
)
public class MineSupportLag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mine_support_lag_id")
    private Long mineSupportLagId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "mine_support_type_id", nullable = false)
    private MineSupportType mineSupportType;

    @Column(name = "mine_support_lag_distance", nullable = false, precision = 19, scale = 6)
    private BigDecimal mineSupportLagDistance;

    @Column(name = "mine_support_lag_time", nullable = false, precision = 19, scale = 6)
    private BigDecimal mineSupportLagTime;
}