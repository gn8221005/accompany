package com.accompany.business.region.domain.vo;

import com.accompany.business.region.domain.entity.Region;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;

/**
 * 管理端地区展示对象
 *
 * @author accompany
 */
@Data
@Schema(description = "地区展示对象")
public class RegionVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "地区ID")
    private Long id;

    @Schema(description = "上级地区ID")
    private Long parentId;

    @Schema(description = "地区名称")
    private String regionName;

    @Schema(description = "地区代码")
    private String regionCode;

    @Schema(description = "地区级别：1省、2市、3区县")
    private Integer regionLevel;

    @Schema(description = "排序")
    private Integer sortNum;

    @Schema(description = "归属部门ID")
    private Long deptId;

    @Schema(description = "下级地区")
    private List<RegionVO> children = new ArrayList<>();

    public static RegionVO from(Region region) {
        RegionVO vo = new RegionVO();
        vo.setId(region.getId());
        vo.setParentId(region.getParentId());
        vo.setRegionName(region.getRegionName());
        vo.setRegionCode(region.getRegionCode());
        vo.setRegionLevel(region.getRegionLevel());
        vo.setSortNum(region.getSortNum());
        vo.setDeptId(region.getDeptId());
        return vo;
    }
}
