package com.mining.koscheithedeathless.design.devsupport.dto;

import lombok.Getter;
import lombok.Setter;

// DTO значения характеристики крепи — вариант выбора для поля характеристики в форме
@Getter
@Setter
public class SupportAttributeValueDto {
    private Long supportAttributeValueId;
    private Long supportAttributeId;
    private String supportAttributeValueCodeEn;
    private String supportAttributeValueCodeRu;
    private String supportAttributeValueNameEn;
    private String supportAttributeValueNameRu;
    private String supportAttributeValueDescription;
}