package com.mining.koscheithedeathless.design.devworkingpurpose.dto;

import lombok.Data;
import java.util.List;

@Data
public class MineWorkingPurposeSchemeDto {
    private Long organizationId;
    private List<MineWorkingPurposeDto> purposes;
}