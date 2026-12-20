package com.accompany.business.attendant.domain.entity;

import com.accompany.business.attendant.domain.enums.AttendantStatusEnum;
import com.accompany.business.attendant.domain.enums.CertificationStatusEnum;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 陪诊师
 *
 * @author accompany
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("accompanying_medical_attendant")
public class AccompanyingMedicalAttendant implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String avatar;

    private String username;

    private String account;

    private String password;

    private String openId;

    private Integer sex;

    private Integer age;

    private String phone;

    private String realName;

    private String idCard;

    private String experienceDesc;

    private AttendantStatusEnum status;

    private CertificationStatusEnum certificationStatus;

    private Long homeCityId;

    private Long homeDistrictId;

    private String homeAddress;

    private BigDecimal homeLongitude;

    private BigDecimal homeLatitude;

    private Long deptId;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Integer deleted;
}
