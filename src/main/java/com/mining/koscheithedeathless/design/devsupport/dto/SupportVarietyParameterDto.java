package com.mining.koscheithedeathless.design.devsupport.dto;

import lombok.Getter;
import lombok.Setter;

// DTO привязки «разновидность к параметру» — определяет, какое поле параметра
// и с какой единицей измерения показывать в форме после выбора разновидности крепи
@Getter
@Setter
public class SupportVarietyParameterDto {
    private Long supportParameterId;
    private String parameterCodeEn;
    private String parameterNameRu;
    private Long unitId;
    private String unitCodeEn;
    private String unitNameRu;
}