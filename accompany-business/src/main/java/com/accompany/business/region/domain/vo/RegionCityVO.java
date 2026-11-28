package com.accompany.business.region.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import lombok.Data;

/**
 * 城市选项展示对象（医院等业务选择到市级时使用）
 *
 * @author accompany
 */
@Data
@Schema(description = "城市选项")
public class RegionCityVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "城市ID（region.id）")
    private Long id;

    @Schema(description = "城市名称")
    private String name;

    @Schema(description = "省份ID")
    private Long provinceId;

    @Schema(description = "省份名称")
    private String provinceName;

    @Schema(description = "城市所属部门ID")
    private Long deptId;
}
