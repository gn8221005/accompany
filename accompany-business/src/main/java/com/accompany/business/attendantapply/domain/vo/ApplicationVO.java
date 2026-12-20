package com.accompany.business.attendantapply.domain.vo;

import com.accompany.business.attendantapply.domain.entity.ApplyAccompanyingMedicalAttendant;
import com.accompany.business.attendantapply.domain.enums.ApplyStatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 管理端陪诊师申请列表项
 *
 * @author accompany
 */
@Data
@Schema(description = "管理端陪诊师申请列表项")
public class ApplicationVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "申请ID")
    private Long id;

    @Schema(description = "头像地址")
    private String avatar;

    @Schema(description = "真实姓名")
    private String realName;

    @Schema(description = "身份证号（脱敏）")
    private String idCard;

    @Schema(description = "手机号（脱敏）")
    private String phone;

    @Schema(description = "性别：0女、1男")
    private Integer sex;

    @Schema(description = "年龄")
    private Integer age;

    @Schema(description = "申请状态")
    private ApplyStatusEnum status;

    @Schema(description = "申请时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    public static ApplicationVO from(ApplyAccompanyingMedicalAttendant application) {
        ApplicationVO vo = new ApplicationVO();
        vo.setId(application.getId());
        vo.setAvatar(application.getAvatar());
        vo.setRealName(application.getRealName());
        vo.setIdCard(application.getIdCard());
        vo.setPhone(application.getPhone());
        vo.setSex(application.getSex());
        vo.setAge(application.getAge());
        vo.setStatus(application.getStatus());
        vo.setCreateTime(application.getCreateTime());
        return vo;
    }
}
