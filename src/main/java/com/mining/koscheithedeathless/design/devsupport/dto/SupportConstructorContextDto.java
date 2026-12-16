package com.mining.koscheithedeathless.design.devsupport.dto;

import com.mining.koscheithedeathless.design.devclassification.dto.MineGeologicalStabilityClassDto;
import com.mining.koscheithedeathless.design.devworkingpurpose.dto.MineWorkingPurposeSchemeDto;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

// DTO контекста страницы конструктора крепи — всё, что нужно для инициализации support.html:
// плитки классов устойчивости, плитки схем назначения, кнопки типов крепи и список существующих схем
@Getter
@Setter
public class SupportConstructorContextDto {

    /** Геологические классы устойчивости рудника (плитки слева вверху) */
    private List<MineGeologicalStabilityClassDto> stabilityClasses;

    /** Схемы назначения горной выработки (плитки справа вверху) */
    private List<MineWorkingPurposeSchemeDto> workingPurposeSchemes;

    /** Типы крепи (кнопки внизу) — все из справочника */
    private List<SupportTypeDto> supportTypes;

    /** Существующие схемы крепи рудника (список с кнопками редактировать/удалить) */
    private List<MineSupportSchemeListItemDto> schemes;
}