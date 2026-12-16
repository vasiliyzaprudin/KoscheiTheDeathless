package com.mining.koscheithedeathless.design.devsupport.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// Таблица типов крепи рудников

@Getter
@Setter
@Entity
@Table(name = "mine_support_types")
public class MineSupportType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mine_support_type_id")
    private Long mineSupportTypeId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "mine_support_scheme_id", nullable = false)
    private MineSupportScheme mineSupportScheme;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "support_type_id", nullable = false)
    private SupportType supportType;

    @Column(name = "sequence_number", nullable = false)
    private Integer sequenceNumber;
}