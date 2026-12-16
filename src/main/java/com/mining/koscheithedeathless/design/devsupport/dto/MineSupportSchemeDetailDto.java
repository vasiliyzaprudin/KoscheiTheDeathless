package com.mining.koscheithedeathless.design.devsupport.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

// DTO деталей схемы крепи рудника — загружается при нажатии «Редактировать»
// для заполнения формы существующими данными
@Getter
@Setter
public class MineSupportSchemeDetailDto {
    private Long mineSupportSchemeId;
    private Long organizationId;
    private Long mineGeologicalStabilityClassId;
    private Long mineWorkingPurposeSchemeId;
    private List<MineSupportTypeDetailDto> supportTypes;
}