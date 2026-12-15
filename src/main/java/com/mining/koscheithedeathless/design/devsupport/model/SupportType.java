package com.mining.koscheithedeathless.design.devsupport.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

//Справочник типов крепи

@Getter
@Setter
@Entity
@Table(name = "support_types")
public class SupportType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "support_type_id")
    private Long supportTypeId;

    @Column(name = "support_type_code_en", nullable = false, unique = true, length = 10)
    private String supportTypeCodeEn;

    @Column(name = "support_type_code_ru", nullable = false, unique = true, length = 10)
    private String supportTypeCodeRu;

    @Column(name = "support_type_name_en", nullable = false, unique = true, length = 50)
    private String supportTypeNameEn;

    @Column(name = "support_type_name_ru", nullable = false, unique = true, length = 50)
    private String supportTypeNameRu;

    @Column(name = "support_type_description", nullable = false, length = 1000)
    private String supportTypeDescription;
}
