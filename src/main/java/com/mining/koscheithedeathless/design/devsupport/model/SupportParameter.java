package com.mining.koscheithedeathless.design.devsupport.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.mining.koscheithedeathless.unit.Unit;

// Справочник параметров крепи

@Getter
@Setter
@Entity
@Table(name = "support_parameters")
public class SupportParameter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "support_parameter_id")
    private Long supportParameterId;

    @Column(name = "parameter_code_en", nullable = false, unique = true, length = 10)
    private String parameterCodeEn;

    @Column(name = "parameter_code_ru", nullable = false, unique = true, length = 10)
    private String parameterCodeRu;

    @Column(name = "parameter_name_en", nullable = false, unique = true, length = 50)
    private String parameterNameEn;

    @Column(name = "parameter_name_ru", nullable = false, unique = true, length = 50)
    private String parameterNameRu;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "unit_id")
    private Unit unit;
}