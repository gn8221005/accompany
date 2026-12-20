package com.accompany.business.appointment.service.impl;

import com.accompany.business.appointment.domain.entity.Appointment;
import com.accompany.business.appointment.mapper.AppointmentMapper;
import com.accompany.business.appointment.service.AppointmentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 预约单服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl extends ServiceImpl<AppointmentMapper, Appointment>
        implements AppointmentService {

    @Override
    public List<Long> listIdsByNames(String hospitalName, String patientName) {
        boolean hasHospital = StringUtils.hasText(hospitalName);
        boolean hasPatient = StringUtils.hasText(patientName);
        if (!hasHospital && !hasPatient) {
            return Collections.emptyList();
        }
        return lambdaQuery()
                .select(Appointment::getId)
                .like(hasHospital, Appointment::getItemHospitalName, hospitalName)
                .like(hasPatient, Appointment::getItemPatientName, patientName)
                .list()
                .stream()
                .map(Appointment::getId)
                .toList();
    }

    @Override
    public Map<Long, Appointment> mapByIds(Collection<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyMap();
        }
        return listByIds(ids).stream()
                .collect(Collectors.toMap(Appointment::getId, Function.identity()));
    }
}
