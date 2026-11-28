package com.accompany.business.hospital.domain.vo;

import com.accompany.business.hospital.domain.entity.Hospital;
import com.accompany.business.hospital.domain.enums.HospitalLevelEnum;
import com.accompany.business.hospital.domain.enums.HospitalTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 管理端医院展示对象
 *
 * @author accompany
 */
@Data
@Schema(description = "医院展示对象")
public class HospitalVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "医院ID")
    private Long id;

    @Schema(description = "医院图片地址")
    private String avatar;

    @Schema(description = "医院名称")
    private String name;

    @Schema(description = "医院等级：0三甲、1三乙、2三丙、3二甲、4二乙、5二丙、6一甲、7一乙、8一丙")
    private HospitalLevelEnum level;

    @Schema(description = "医院类型：0综合医院、1专科医院")
    private HospitalTypeEnum type;

    @Schema(description = "医院简介")
    private String introduction;

    @Schema(description = "医院地址")
    private String address;

    @Schema(description = "经度")
    private BigDecimal longitude;

    @Schema(description = "纬度")
    private BigDecimal latitude;

    @Schema(description = "所在城市ID")
    private Long cityId;

    @Schema(description = "归属部门ID")
    private Long deptId;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    public static HospitalVO from(Hospital hospital) {
        HospitalVO vo = new HospitalVO();
        vo.setId(hospital.getId());
        vo.setAvatar(hospital.getAvatar());
        vo.setName(hospital.getName());
        vo.setLevel(hospital.getLevel());
        vo.setType(hospital.getType());
        vo.setIntroduction(hospital.getIntroduction());
        vo.setAddress(hospital.getAddress());
        vo.setLongitude(hospital.getLongitude());
        vo.setLatitude(hospital.getLatitude());
        vo.setCityId(hospital.getCityId());
        vo.setDeptId(hospital.getDeptId());
        vo.setCreateTime(hospital.getCreateTime());
        vo.setUpdateTime(hospital.getUpdateTime());
        return vo;
    }
}
