package com.accompany.business.attendant.service;

import com.accompany.business.attendant.domain.dto.AttendantDTO;
import com.accompany.business.attendant.domain.dto.AttendantQuery;
import com.accompany.business.attendant.domain.entity.AccompanyingMedicalAttendant;
import com.accompany.business.attendant.domain.enums.AttendantStatusEnum;
import com.accompany.business.attendant.domain.vo.AttendantDetailVO;
import com.accompany.business.attendant.domain.vo.AttendantVO;
import com.accompany.common.core.domain.ScopedIdQuery;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 陪诊师服务
 *
 * @author accompany
 */
public interface AttendantService extends IService<AccompanyingMedicalAttendant> {

    /**
     * 管理端陪诊师分页
     */
    IPage<AttendantVO> page(AttendantQuery query);

    /**
     * 管理端陪诊师详情
     */
    AttendantDetailVO getDetail(ScopedIdQuery query);

    /**
     * 编辑回显资料
     */
    AttendantDTO getUpdateInfo(ScopedIdQuery query);

    /**
     * 修改陪诊师资料
     */
    void update(ScopedIdQuery query, AttendantDTO dto);

    /**
     * 启用或禁用陪诊师账号
     */
    void changeStatus(ScopedIdQuery query, AttendantStatusEnum status);

    /**
     * 删除陪诊师
     */
    void remove(ScopedIdQuery query);

    /**
     * 按真实姓名查询陪诊师ID
     */
    List<Long> listIdsByRealName(String realName);
}
