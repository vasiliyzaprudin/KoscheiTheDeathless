package com.mining.koscheithedeathless.unit;

import lombok.Getter;
import lombok.Setter;

// DTO единицы измерения — отдаётся для отображения единицы измерения рядом с полем параметра
@Getter
@Setter
public class UnitDto {
    private Long unitId;
    private String unitCodeEn;
    private String unitCodeRu;
    private String unitNameEn;
    private String unitNameRu;
}