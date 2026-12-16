package com.mining.koscheithedeathless.design.devsupport.dto;

import lombok.Getter;
import lombok.Setter;

// DTO типа крепи — отдаётся для выбора типа крепи в конструкторе схем крепи
@Getter
@Setter
public class SupportTypeDto {
    private Long supportTypeId;
    private String supportTypeCodeEn;
    private String supportTypeCodeRu;
    private String supportTypeNameEn;
    private String supportTypeNameRu;
}