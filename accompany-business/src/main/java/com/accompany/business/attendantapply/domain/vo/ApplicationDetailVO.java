package com.accompany.business.attendantapply.domain.vo;

import com.accompany.business.attendantapply.domain.entity.ApplyAccompanyingMedicalAttendant;
import com.accompany.business.attendantapply.domain.enums.ApplyStatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 管理端陪诊师申请详情
 *
 * @author accompany
 */
@Data
@Schema(description = "管理端陪诊师申请详情")
public class ApplicationDetailVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "申请ID")
    private Long id;

    @Schema(description = "陪诊师ID")
    private Long accompanyingMedicalAttendantId;

    @Schema(description = "头像地址")
    private String avatar;

    @Schema(description = "真实姓名")
    private String realName;

    @Schema(description = "身份证号")
    private String idCard;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "性别：0女、1男")
    private Integer sex;

    @Schema(description = "年龄")
    private Integer age;

    @Schema(description = "身份证正面照")
    private String frontImage;

    @Schema(description = "身份证反面照")
    private String backImage;

    @Schema(description = "申请状态")
    private ApplyStatusEnum status;

    @Schema(description = "服务城市ID（JSON）")
    private String serviceCityId;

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

    @Schema(description = "熟悉医院ID（JSON）")
    private String familiarHospitalId;

    @Schema(description = "熟悉科室（按医院分组JSON）")
    private String familiarDepartmentId;

    @Schema(description = "经验描述")
    private String experienceDesc;

    @Schema(description = "审核意见")
    private String checkOpinion;

    @Schema(description = "审核人")
    private String checkUser;

    @Schema(description = "审核时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime checkTime;

    @Schema(description = "申请时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    public static ApplicationDetailVO from(ApplyAccompanyingMedicalAttendant application) {
        ApplicationDetailVO vo = new ApplicationDetailVO();
        vo.setId(application.getId());
        vo.setAccompanyingMedicalAttendantId(application.getAccompanyingMedicalAttendantId());
        vo.setAvatar(application.getAvatar());
        vo.setRealName(application.getRealName());
        vo.setIdCard(application.getIdCard());
        vo.setPhone(application.getPhone());
        vo.setSex(application.getSex());
        vo.setAge(application.getAge());
        vo.setFrontImage(application.getFrontImage());
        vo.setBackImage(application.getBackImage());
        vo.setStatus(application.getStatus());
        vo.setServiceCityId(application.getServiceCityId());
        vo.setHomeCityId(application.getHomeCityId());
        vo.setHomeDistrictId(application.getHomeDistrictId());
        vo.setHomeAddress(application.getHomeAddress());
        vo.setHomeLongitude(application.getHomeLongitude());
        vo.setHomeLatitude(application.getHomeLatitude());
        vo.setFamiliarHospitalId(application.getFamiliarHospitalId());
        vo.setFamiliarDepartmentId(application.getFamiliarDepartmentId());
        vo.setExperienceDesc(application.getExperienceDesc());
        vo.setCheckOpinion(application.getCheckOpinion());
        vo.setCheckUser(application.getCheckUser());
        vo.setCheckTime(application.getCheckTime());
        vo.setCreateTime(application.getCreateTime());
        return vo;
    }
}
