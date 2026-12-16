package com.mining.koscheithedeathless.design.devsupport.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// Таблица разновидностей крепи рудников

@Getter
@Setter
@Entity
@Table(
        name = "mine_support_varieties",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_mine_support_varieties_type_variety",
                columnNames = {"mine_support_type_id", "support_variety_id"}
        )
)
public class MineSupportVariety {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mine_support_variety_id")
    private Long mineSupportVarietyId;

    // FK на тип крепи рудника
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "mine_support_type_id", nullable = false)
    private MineSupportType mineSupportType;

    // FK на разновидность крепи (справочник)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "support_variety_id", nullable = false)
    private SupportVariety supportVariety;
}