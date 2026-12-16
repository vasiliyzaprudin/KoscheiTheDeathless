package com.mining.koscheithedeathless.design.devsupport.dto;

import lombok.Getter;
import lombok.Setter;

// DTO разновидности крепи — отдаётся для выпадающего списка разновидностей под выбранным типом крепи
@Getter
@Setter
public class SupportVarietyDto {
    private Long supportVarietyId;
    private Long supportTypeId;
    private String supportVarietyCodeEn;
    private String supportVarietyCodeRu;
    private String supportVarietyNameEn;
    private String supportVarietyNameRu;
    private String supportVarietyDescription;
    private String supportVarietyInstallationProcessDescription;
}