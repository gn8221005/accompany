package com.accompany.attendant.controller.region;

import com.accompany.business.region.domain.vo.RegionOptionVO;
import com.accompany.business.region.service.RegionService;
import com.accompany.common.annotation.Anonymous;
import com.accompany.common.core.domain.R;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 陪诊师端地区接口
 *
 * @author accompany
 */
@RestController("attendantRegionController")
@RequestMapping("/api/attendant/region")
@RequiredArgsConstructor
public class RegionController {

    private final RegionService regionService;

    @Anonymous
    @GetMapping("/tree")
    public R<List<RegionOptionVO>> tree() {
        return R.ok(regionService.optionTree());
    }
}
