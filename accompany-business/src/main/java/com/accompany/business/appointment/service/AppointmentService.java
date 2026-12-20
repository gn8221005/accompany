package com.accompany.business.appointment.service;

import com.accompany.business.appointment.domain.entity.Appointment;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 预约单服务
 *
 * @author accompany
 */
public interface AppointmentService extends IService<Appointment> {

    /**
     * 按医院名称、就诊人姓名查询预约单ID，条件为空时不参与过滤。
     */
    List<Long> listIdsByNames(String hospitalName, String patientName);

    /**
     * 批量查询预约单，key 为预约单ID。
     */
    Map<Long, Appointment> mapByIds(Collection<Long> ids);
}
