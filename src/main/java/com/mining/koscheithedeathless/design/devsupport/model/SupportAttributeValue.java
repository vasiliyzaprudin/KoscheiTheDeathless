package com.mining.koscheithedeathless.design.devsupport.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// Справочник значений характеристик крепи

@Getter
@Setter
@Entity
@Table(name = "support_attribute_values")
public class SupportAttributeValue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "support_attribute_value_id")
    private Long supportAttributeValueId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "support_attribute_id", nullable = false)
    private SupportAttribute supportAttribute;

    @Column(name = "support_attribute_value_code_en", nullable = false, unique = true, length = 10)
    private String supportAttributeValueCodeEn;

    @Column(name = "support_attribute_value_code_ru", nullable = false, unique = true, length = 10)
    private String supportAttributeValueCodeRu;

    @Column(name = "support_attribute_value_name_en", nullable = false, unique = true, length = 50)
    private String supportAttributeValueNameEn;

    @Column(name = "support_attribute_value_name_ru", nullable = false, unique = true, length = 50)
    private String supportAttributeValueNameRu;

    @Column(name = "support_attribute_value_description", nullable = false, length = 1000)
    private String supportAttributeValueDescription;
}