package com.accompany.business.region.domain.vo;

import com.accompany.business.region.domain.entity.Region;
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
public class RegionOptionVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String code;

    private String name;

    private Integer level;

    private List<RegionOptionVO> children = new ArrayList<>();

    public static RegionOptionVO from(Region region) {
        RegionOptionVO vo = new RegionOptionVO();
        vo.setCode(region.getRegionCode());
        vo.setName(region.getRegionName());
        vo.setLevel(region.getRegionLevel());
        return vo;
    }
}
