package com.accompany.business.appointment.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 预约单
 *
 * @author accompany
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("appointment")
public class Appointment implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long userId;

    private Integer hospitalItemId;

    private Long departmentId;

    private String departmentName;

    private LocalDateTime serviceTime;

    private LocalDateTime serviceActualEndTime;

    private LocalDateTime serviceReservedEndTime;

    private Long patientId;

    private String phone;

    private String medicalContent;

    private String demand;

    private Integer status;

    private Long itemId;

    private String itemName;

    private String itemImage;

    private String itemDescription;

    private String itemServiceContent;

    private String itemHospitalName;

    private String itemRelation;

    private String itemPatientName;

    private String itemPatientPhone;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Integer deleted;
}
