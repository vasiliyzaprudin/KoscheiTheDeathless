package com.mining.koscheithedeathless.design.devworkingpurpose.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "mine_working_purposes")
public class MineWorkingPurpose {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long mineWorkingPurposeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mine_working_purpose_scheme_id", nullable = false)
    private MineWorkingPurposeScheme scheme;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "working_category_id", nullable = false)
    private WorkingCategory workingCategory;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "working_purpose_id", nullable = false)
    private WorkingPurpose workingPurpose;

    @Column(name = "mine_working_purpose_sequence_number", nullable = false)
    private Integer sequenceNumber;
}
