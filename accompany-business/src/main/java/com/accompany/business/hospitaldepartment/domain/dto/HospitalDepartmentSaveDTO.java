package com.accompany.business.hospitaldepartment.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.Data;

/**
 * 医院开设科室整包保存参数
 *
 * @author accompany
 */
@Data
@Schema(description = "医院开设科室整包保存参数")
public class HospitalDepartmentSaveDTO {

    @Schema(description = "开设的科室ID列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "科室列表不能为空")
    private List<@NotNull(message = "科室ID不能为空") Long> departmentIds;
}
