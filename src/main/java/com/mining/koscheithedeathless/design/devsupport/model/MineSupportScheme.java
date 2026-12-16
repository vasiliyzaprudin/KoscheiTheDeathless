package com.mining.koscheithedeathless.design.devsupport.model;

import com.mining.koscheithedeathless.design.devclassification.model.MineGeologicalStabilityClass;
import com.mining.koscheithedeathless.design.devworkingpurpose.model.MineWorkingPurposeScheme;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// Таблица схем крепи рудников
// На пару (класс устойчивости + схема назначения) может быть несколько схем крепи

@Getter
@Setter
@Entity
@Table(name = "mine_support_schemes")
public class MineSupportScheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mine_support_scheme_id")
    private Long mineSupportSchemeId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "mine_geological_stability_class_id", nullable = false)
    private MineGeologicalStabilityClass mineGeologicalStabilityClass;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "mine_working_purpose_scheme_id", nullable = false)
    private MineWorkingPurposeScheme mineWorkingPurposeScheme;
}