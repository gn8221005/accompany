package com.accompany.business.hospital.domain.dto;

import com.accompany.business.hospital.domain.enums.HospitalLevelEnum;
import com.accompany.business.hospital.domain.enums.HospitalTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import lombok.Data;

/**
 * 医院新增/修改入参
 *
 * @author accompany
 */
@Data
@Schema(description = "医院新增/修改入参")
public class HospitalDTO {

    @Schema(description = "医院名称")
    @NotBlank(message = "请输入医院名称")
    @Size(max = 255, message = "医院名称不能超过255个字符")
    private String name;

    @Schema(description = "医院图片地址")
    @NotBlank(message = "请上传医院图片")
    @Size(max = 255, message = "图片地址不能超过255个字符")
    private String avatar;

    @Schema(description = "医院等级：0三甲、1三乙、2三丙、3二甲、4二乙、5二丙、6一甲、7一乙、8一丙")
    @NotNull(message = "请选择医院等级")
    private HospitalLevelEnum level;

    @Schema(description = "医院类型：0综合医院、1专科医院")
    @NotNull(message = "请选择医院类型")
    private HospitalTypeEnum type;

    @Schema(description = "所在城市ID（region.id）")
    @NotNull(message = "请选择所在城市")
    private Long cityId;

    @Schema(description = "医院简介")
    @Size(max = 5000, message = "医院简介不能超过5000个字符")
    private String introduction;

    @Schema(description = "医院地址")
    @NotBlank(message = "请通过地图选择医院地址")
    @Size(max = 2000, message = "医院地址不能超过2000个字符")
    private String address;

    @Schema(description = "经度")
    @NotNull(message = "请通过地图选择位置")
    @DecimalMin(value = "-180", message = "经度不正确")
    @DecimalMax(value = "180", message = "经度不正确")
    private BigDecimal longitude;

    @Schema(description = "纬度")
    @NotNull(message = "请通过地图选择位置")
    @DecimalMin(value = "-90", message = "纬度不正确")
    @DecimalMax(value = "90", message = "纬度不正确")
    private BigDecimal latitude;
}
