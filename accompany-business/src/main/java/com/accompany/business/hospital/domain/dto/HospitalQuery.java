package com.accompany.business.hospital.domain.dto;

import com.accompany.business.hospital.domain.enums.HospitalLevelEnum;
import com.accompany.business.hospital.domain.enums.HospitalTypeEnum;
import com.accompany.common.core.domain.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 医院列表查询条件
 *
 * @author accompany
 */
@Data
@Schema(description = "医院列表查询条件")
public class HospitalQuery extends BaseEntity {

    @Schema(description = "页码")
    @Min(value = 1, message = "页码不正确")
    private Integer pageNum = 1;

    @Schema(description = "每页条数")
    @Min(value = 1, message = "每页条数不正确")
    @Max(value = 100, message = "每页最多查询100条")
    private Integer pageSize = 10;

    @Schema(description = "医院名称，模糊匹配")
    @Size(max = 255, message = "医院名称不能超过255个字符")
    private String name;

    @Schema(description = "所在城市ID")
    @Min(value = 1, message = "所在城市不正确")
    private Long cityId;

    @Schema(description = "医院等级：0三甲、1三乙、2三丙、3二甲、4二乙、5二丙、6一甲、7一乙、8一丙")
    private HospitalLevelEnum level;

    @Schema(description = "医院类型：0综合医院、1专科医院")
    private HospitalTypeEnum type;

    @Schema(description = "创建时间开始（yyyy-MM-dd）")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate beginTime;

    @Schema(description = "创建时间结束（yyyy-MM-dd）")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endTime;
}
