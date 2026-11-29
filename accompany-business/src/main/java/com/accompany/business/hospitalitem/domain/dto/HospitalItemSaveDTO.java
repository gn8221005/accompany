package com.accompany.business.hospitalitem.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;
import lombok.Data;

/**
 * 医院服务项目整包保存入参
 *
 * @author accompany
 */
@Data
@Schema(description = "医院服务项目整包保存入参")
public class HospitalItemSaveDTO {

    @Schema(description = "服务项目列表，传空数组表示清空该医院的服务配置")
    @NotNull(message = "服务项目列表不能为空")
    @Size(max = 200, message = "服务项目不能超过200个")
    @Valid
    private List<HospitalItemDTO> items;
}
