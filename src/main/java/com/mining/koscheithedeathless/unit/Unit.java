package com.mining.koscheithedeathless.unit;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// Справочник единиц измерения

@Getter
@Setter
@Entity
@Table(name = "units")
public class Unit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "unit_id")
    private Long unitId;

    @Column(name = "unit_code_en", nullable = false, unique = true, length = 10)
    private String unitCodeEn;

    @Column(name = "unit_code_ru", nullable = false, unique = true, length = 10)
    private String unitCodeRu;

    @Column(name = "unit_name_en", nullable = false, unique = true, length = 50)
    private String unitNameEn;

    @Column(name = "unit_name_ru", nullable = false, unique = true, length = 50)
    private String unitNameRu;
}