package com.mining.koscheithedeathless.design.devsupport.dto;

import lombok.Getter;
import lombok.Setter;

// DTO строки списка схем крепи рудника — отображается в списке с кнопками «Редактировать»/«Удалить»
@Getter
@Setter
public class MineSupportSchemeListItemDto {
    private Long mineSupportSchemeId;

    private Long mineGeologicalStabilityClassId;
    private String mineGeologicalStabilityClassCode;
    private String geologicalStabilityClassCodeRu;

    private Long mineWorkingPurposeSchemeId;
    private String mineWorkingPurposeSchemeCode;
    private String mineWorkingPurposeSchemeDescription;
}