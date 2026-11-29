package com.accompany.business.hospitalitem.service;

import com.accompany.business.hospitalitem.domain.dto.HospitalItemSaveDTO;
import com.accompany.business.hospitalitem.domain.entity.HospitalItem;
import com.accompany.business.hospitalitem.domain.vo.HospitalItemOptionVO;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 医院-服务项目关联服务
 *
 * @author gn
 * @since 2026-08-16
 */
public interface IHospitalItemService extends IService<HospitalItem> {

    /**
     * 查询某医院的服务项目配置选项
     */
    List<HospitalItemOptionVO> listOptions(Long hospitalId);

    /**
     * 整包保存某医院的服务项目与价格：先删后增
     */
    void updateItems(Long hospitalId, HospitalItemSaveDTO dto);
}
