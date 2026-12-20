package com.accompany.business.attendant.domain.vo;

import com.accompany.business.attendant.domain.entity.AccompanyingMedicalAttendant;
import com.accompany.business.attendant.domain.enums.AttendantStatusEnum;
import com.accompany.business.attendant.domain.enums.CertificationStatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 管理端陪诊师列表项
 *
 * @author accompany
 */
@Data
@Schema(description = "管理端陪诊师列表项")
public class AttendantVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "陪诊师ID")
    private Long id;

    @Schema(description = "头像地址")
    private String avatar;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "账号")
    private String account;

    @Schema(description = "手机号（脱敏）")
    private String phone;

    @Schema(description = "性别：0女、1男")
    private Integer sex;

    @Schema(description = "年龄")
    private Integer age;

    @Schema(description = "账号状态")
    private AttendantStatusEnum status;

    @Schema(description = "认证状态")
    private CertificationStatusEnum certificationStatus;

    @Schema(description = "注册时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    public static AttendantVO from(AccompanyingMedicalAttendant attendant) {
        AttendantVO vo = new AttendantVO();
        vo.setId(attendant.getId());
        vo.setAvatar(attendant.getAvatar());
        vo.setUsername(attendant.getUsername());
        vo.setAccount(attendant.getAccount());
        vo.setPhone(attendant.getPhone());
        vo.setSex(attendant.getSex());
        vo.setAge(attendant.getAge());
        vo.setStatus(attendant.getStatus());
        vo.setCertificationStatus(attendant.getCertificationStatus());
        vo.setCreateTime(attendant.getCreateTime());
        return vo;
    }
}
