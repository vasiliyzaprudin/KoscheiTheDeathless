package com.mining.koscheithedeathless.design.devsupport.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// Таблица значений характеристик крепи рудников

@Getter
@Setter
@Entity
@Table(
        name = "mine_support_attributes_values",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_mine_support_attr_values_variety_attribute",
                columnNames = {"mine_support_variety_id", "support_attribute_id"}
        )
)
public class MineSupportAttributeValue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mine_support_attribute_value_id")
    private Long mineSupportAttributeValueId;

    // FK на разновидность крепи рудника
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "mine_support_variety_id", nullable = false)
    private MineSupportVariety mineSupportVariety;

    // FK на характеристику (справочник)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "support_attribute_id", nullable = false)
    private SupportAttribute supportAttribute;

    // FK на значение характеристики (справочник)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "support_attribute_value_id", nullable = false)
    private SupportAttributeValue supportAttributeValue;
}