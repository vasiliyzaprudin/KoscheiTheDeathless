package com.mining.koscheithedeathless.design.devsupport.dto;

import lombok.Getter;
import lombok.Setter;

// DTO параметра крепи — отдаётся для полей ввода значений параметров (с единицей измерения)
@Getter
@Setter
public class SupportParameterDto {
    private Long supportParameterId;
    private String parameterCodeEn;
    private String parameterCodeRu;
    private String parameterNameEn;
    private String parameterNameRu;
    private Long unitId;
    private String unitCodeEn;
    private String unitNameRu;
}