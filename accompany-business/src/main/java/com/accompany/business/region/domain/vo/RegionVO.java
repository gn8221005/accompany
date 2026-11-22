package com.accompany.business.region.domain.vo;

import com.accompany.business.region.domain.entity.Region;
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
public class RegionVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long parentId;

    private String regionName;

    private String regionCode;

    private Integer regionLevel;

    private Integer sortNum;

    private Long deptId;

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
