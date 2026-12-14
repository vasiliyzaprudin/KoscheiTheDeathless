package com.mining.koscheithedeathless.design.devworkingpurpose.dto;

import lombok.Data;

@Data
public class MineWorkingPurposeDto {

    private Long workingCategoryId;
    private Long workingPurposeId;
    private Integer sequenceNumber;

    private String workingCategoryName;
    private String workingPurposeName;
}