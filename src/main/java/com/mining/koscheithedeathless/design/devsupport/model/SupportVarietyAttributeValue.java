package com.mining.koscheithedeathless.design.devsupport.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// Справочник связи разновидностей и значений характеристик крепи

@Getter
@Setter
@Entity
@Table(
        name = "support_varieties_attribute_values",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_support_varieties_attribute_values_pair",
                columnNames = {"support_variety_id", "support_attribute_value_id"}
        )
)
public class SupportVarietyAttributeValue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "support_variety_attribute_value_id")
    private Long supportVarietyAttributeValueId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "support_variety_id", nullable = false)
    private SupportVariety supportVariety;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "support_attribute_value_id", nullable = false)
    private SupportAttributeValue supportAttributeValue;
}