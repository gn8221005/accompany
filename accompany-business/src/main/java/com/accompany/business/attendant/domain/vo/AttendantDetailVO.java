package com.accompany.business.attendant.domain.vo;

import com.accompany.business.attendant.domain.entity.AccompanyingMedicalAttendant;
import com.accompany.business.attendant.domain.enums.AttendantStatusEnum;
import com.accompany.business.attendant.domain.enums.CertificationStatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 管理端陪诊师详情
 *
 * @author accompany
 */
@Data
@Schema(description = "管理端陪诊师详情")
public class AttendantDetailVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "陪诊师ID")
    private Long id;

    @Schema(description = "头像地址")
    private String avatar;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "账号")
    private String account;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "性别：0女、1男")
    private Integer sex;

    @Schema(description = "年龄")
    private Integer age;

    @Schema(description = "账号状态")
    private AttendantStatusEnum status;

    @Schema(description = "认证状态")
    private CertificationStatusEnum certificationStatus;

    @Schema(description = "真实姓名")
    private String realName;

    @Schema(description = "身份证号")
    private String idCard;

    @Schema(description = "经验描述")
    private String experienceDesc;

    @Schema(description = "归属城市ID")
    private Long homeCityId;

    @Schema(description = "常驻区域(区/县)ID")
    private Long homeDistrictId;

    @Schema(description = "所在具体位置详细地址")
    private String homeAddress;

    @Schema(description = "常驻位置经度")
    private BigDecimal homeLongitude;

    @Schema(description = "常驻位置纬度")
    private BigDecimal homeLatitude;

    @Schema(description = "注册时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    public static AttendantDetailVO from(AccompanyingMedicalAttendant attendant) {
        AttendantDetailVO vo = new AttendantDetailVO();
        vo.setId(attendant.getId());
        vo.setAvatar(attendant.getAvatar());
        vo.setUsername(attendant.getUsername());
        vo.setAccount(attendant.getAccount());
        vo.setPhone(attendant.getPhone());
        vo.setSex(attendant.getSex());
        vo.setAge(attendant.getAge());
        vo.setStatus(attendant.getStatus());
        vo.setCertificationStatus(attendant.getCertificationStatus());
        vo.setRealName(attendant.getRealName());
        vo.setIdCard(attendant.getIdCard());
        vo.setExperienceDesc(attendant.getExperienceDesc());
        vo.setHomeCityId(attendant.getHomeCityId());
        vo.setHomeDistrictId(attendant.getHomeDistrictId());
        vo.setHomeAddress(attendant.getHomeAddress());
        vo.setHomeLongitude(attendant.getHomeLongitude());
        vo.setHomeLatitude(attendant.getHomeLatitude());
        vo.setCreateTime(attendant.getCreateTime());
        return vo;
    }
}
