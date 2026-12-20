package com.accompany.business.attendantapply.domain.entity;

import com.accompany.business.attendantapply.domain.enums.ApplyStatusEnum;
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
 * 陪诊师申请
 *
 * @author accompany
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("apply_accompanying_medical_attendant")
public class ApplyAccompanyingMedicalAttendant implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long accompanyingMedicalAttendantId;

    private String avatar;

    private Integer sex;

    private Integer age;

    private String phone;

    private String realName;

    private String idCard;

    private String frontImage;

    private String backImage;

    private ApplyStatusEnum status;

    private String serviceCityId;

    private Long homeCityId;

    private Long homeDistrictId;

    private String homeAddress;

    private BigDecimal homeLongitude;

    private BigDecimal homeLatitude;

    private String familiarHospitalId;

    private String familiarDepartmentId;

    private String experienceDesc;

    private Long deptId;

    private String checkOpinion;

    private String checkUser;

    private LocalDateTime checkTime;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Integer deleted;
}
