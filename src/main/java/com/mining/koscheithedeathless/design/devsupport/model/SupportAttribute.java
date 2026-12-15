package com.mining.koscheithedeathless.design.devsupport.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// Справочник характеристик крепи

@Getter
@Setter
@Entity
@Table(name = "support_attributes")
public class SupportAttribute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "support_attribute_id")
    private Long supportAttributeId;

    @Column(name = "support_attribute_code_en", nullable = false, unique = true, length = 10)
    private String supportAttributeCodeEn;

    @Column(name = "support_attribute_code_ru", nullable = false, unique = true, length = 10)
    private String supportAttributeCodeRu;

    @Column(name = "support_attribute_name_en", nullable = false, unique = true, length = 50)
    private String supportAttributeNameEn;

    @Column(name = "support_attribute_name_ru", nullable = false, unique = true, length = 50)
    private String supportAttributeNameRu;

    @Column(name = "support_attribute_description", nullable = false, length = 1000)
    private String supportAttributeDescription;
}