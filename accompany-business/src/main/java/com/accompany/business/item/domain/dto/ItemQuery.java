package com.accompany.business.item.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 服务信息列表查询条件
 *
 * @author accompany
 */
@Data
@Schema(description = "服务信息列表查询条件")
public class ItemQuery {

    @Schema(description = "页码")
    @Min(value = 1, message = "页码不正确")
    private Integer pageNum = 1;

    @Schema(description = "每页条数")
    @Min(value = 1, message = "每页条数不正确")
    @Max(value = 100, message = "每页最多查询100条")
    private Integer pageSize = 10;

    @Schema(description = "服务名称，模糊匹配")
    @Size(max = 255, message = "服务名称不能超过255个字符")
    private String name;

    @Schema(description = "创建时间开始（yyyy-MM-dd）")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate beginTime;

    @Schema(description = "创建时间结束（yyyy-MM-dd）")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endTime;
}
