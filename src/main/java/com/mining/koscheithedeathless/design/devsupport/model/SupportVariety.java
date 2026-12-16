package com.mining.koscheithedeathless.design.devsupport.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

// Справочник разновидностей крепи

@Getter
@Setter
@Entity
@Table(
        name = "support_varieties",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_support_varieties_type_code_en",
                        columnNames = {"support_type_id", "support_variety_code_en"}
                ),
                @UniqueConstraint(
                        name = "uk_support_varieties_type_code_ru",
                        columnNames = {"support_type_id", "support_variety_code_ru"}
                ),
                @UniqueConstraint(
                        name = "uk_support_varieties_type_name_en",
                        columnNames = {"support_type_id", "support_variety_name_en"}
                ),
                @UniqueConstraint(
                        name = "uk_support_varieties_type_name_ru",
                        columnNames = {"support_type_id", "support_variety_name_ru"}
                )
        }
)
public class SupportVariety {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "support_variety_id")
    private Long supportVarietyId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "support_type_id", nullable = false)
    private SupportType supportType;

    @Column(name = "support_variety_code_en", nullable = false, length = 10)
    private String supportVarietyCodeEn;

    @Column(name = "support_variety_code_ru", nullable = false, length = 10)
    private String supportVarietyCodeRu;

    @Column(name = "support_variety_name_en", nullable = false, length = 50)
    private String supportVarietyNameEn;

    @Column(name = "support_variety_name_ru", nullable = false, length = 50)
    private String supportVarietyNameRu;

    @Column(name = "support_variety_description", nullable = false, length = 1000)
    private String supportVarietyDescription;

    @Column(name = "support_variety_installation_process_description", length = 1000)
    private String supportVarietyInstallationProcessDescription;
}