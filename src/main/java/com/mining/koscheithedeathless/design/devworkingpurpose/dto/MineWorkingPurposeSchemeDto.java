package com.mining.koscheithedeathless.design.devworkingpurpose.dto;

import lombok.Data;
import java.util.List;

@Data
public class MineWorkingPurposeSchemeDto {
    private Long mineWorkingPurposeSchemeId;
    private Long organizationId;
    private String mineWorkingPurposeSchemeCode;
    private String mineWorkingPurposeSchemeDescription;
    private List<MineWorkingPurposeDto> purposes;
}