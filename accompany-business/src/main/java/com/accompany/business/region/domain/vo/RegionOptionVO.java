package com.accompany.business.region.domain.vo;

import com.accompany.business.region.domain.entity.Region;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;

/**
 * 端侧地区只读展示对象
 *
 * @author accompany
 */
@Data
@Schema(description = "地区选项")
public class RegionOptionVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "地区代码")
    private String code;

    @Schema(description = "地区名称")
    private String name;

    @Schema(description = "地区级别：1省、2市")
    private Integer level;

    @Schema(description = "下级地区")
    private List<RegionOptionVO> children = new ArrayList<>();

    public static RegionOptionVO from(Region region) {
        RegionOptionVO vo = new RegionOptionVO();
        vo.setCode(region.getRegionCode());
        vo.setName(region.getRegionName());
        vo.setLevel(region.getRegionLevel());
        return vo;
    }
}
