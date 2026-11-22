package com.accompany.business.region.service;

import com.accompany.business.region.domain.dto.RegionDTO;
import com.accompany.business.region.domain.dto.RegionSortDTO;
import com.accompany.business.region.domain.vo.RegionOptionVO;
import com.accompany.business.region.domain.vo.RegionVO;
import java.util.Collection;
import java.util.List;

/**
 * 地区管理服务
 *
 * @author accompany
 */
public interface RegionService {

    List<RegionVO> list(String keyword, Collection<Long> deptIds);

    List<RegionVO> tree(Collection<Long> deptIds);

    List<RegionOptionVO> optionTree();

    RegionVO get(Long id);

    void insert(RegionDTO dto);

    void update(Long id, RegionDTO dto);

    void remove(Long id);

    void updateSort(RegionSortDTO dto);
}
