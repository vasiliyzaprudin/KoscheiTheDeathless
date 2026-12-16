package com.mining.koscheithedeathless.design.devsupport.dto;

import lombok.Getter;
import lombok.Setter;

// DTO заполненного значения характеристики в деталях схемы — характеристика и выбранное значение
@Getter
@Setter
public class MineSupportAttributeValueDetailDto {
    private Long supportAttributeId;
    private Long supportAttributeValueId;
}