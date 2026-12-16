package com.mining.koscheithedeathless.design.devsupport.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

// DTO запроса на сохранение схемы крепи рудника — корневой объект: рудник, класс устойчивости,
// схема назначения и список типов крепи с разновидностями, значениями и отставаниями.
@Getter
@Setter
public class MineSupportSchemeSaveRequest {

    private Long mineSupportSchemeId;

    @NotNull
    private Long organizationId;

    @NotNull
    private Long mineGeologicalStabilityClassId;

    @NotNull
    private Long mineWorkingPurposeSchemeId;

    @Valid
    @NotNull
    private List<MineSupportTypeSaveRequest> supportTypes;
}