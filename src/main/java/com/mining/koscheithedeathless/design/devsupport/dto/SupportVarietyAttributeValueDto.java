package com.mining.koscheithedeathless.design.devsupport.dto;

import lombok.Getter;
import lombok.Setter;

// DTO привязки «разновидности к значению характеристики» — определяет, какое поле характеристики
// и какие варианты значений показывать в форме после выбора разновидности
@Getter
@Setter
public class SupportVarietyAttributeValueDto {
    private Long supportAttributeId;
    private String supportAttributeCodeEn;
    private String supportAttributeNameRu;
    private Long supportAttributeValueId;
    private String supportAttributeValueCodeEn;
    private String supportAttributeValueNameRu;
}