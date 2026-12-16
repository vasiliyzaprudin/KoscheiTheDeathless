package com.mining.koscheithedeathless.design.devsupport.dto;

import lombok.Getter;
import lombok.Setter;

// DTO характеристики крепи — используется для отображения названия характеристики при заполнении ее значений
@Getter
@Setter
public class SupportAttributeDto {
    private Long supportAttributeId;
    private String supportAttributeCodeEn;
    private String supportAttributeCodeRu;
    private String supportAttributeNameEn;
    private String supportAttributeNameRu;
    private String supportAttributeDescription;
}