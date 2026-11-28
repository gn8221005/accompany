package com.accompany.business.region.domain.dto;

import com.accompany.common.core.domain.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 地区列表查询条件
 *
 * @author accompany
 */
@Data
@Schema(description = "地区列表查询条件")
public class RegionQuery extends BaseEntity {

    @Schema(description = "地区名称或代码")
    @Size(max = 100, message = "地区名称或代码不能超过100个字符")
    private String keyword;
}
