package com.accompany.business.banner.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Data;

/**
 * 轮播图新增/修改入参
 *
 * @author accompany
 */
@Data
@Schema(description = "轮播图新增/修改入参")
public class BannerDTO {

    @Schema(description = "标题")
    @NotBlank(message = "请输入标题")
    @Size(max = 255, message = "标题不能超过255个字符")
    private String title;

    @Schema(description = "图片地址")
    @NotBlank(message = "请上传图片")
    @Size(max = 512, message = "图片地址不能超过512个字符")
    private String imageUrl;

    @Schema(description = "链接地址")
    @Size(max = 512, message = "链接地址不能超过512个字符")
    private String linkUrl;

    @Schema(description = "所属端：1用户端，2陪诊端")
    @NotNull(message = "请选择所属端")
    @Min(value = 1, message = "所属端不正确")
    @Max(value = 2, message = "所属端不正确")
    private Integer belongTo;

    @Schema(description = "排序")
    @NotNull(message = "请输入排序")
    @Min(value = 0, message = "排序不能小于0")
    @Max(value = 999, message = "排序不能大于999")
    private Integer sortOrder;

    @Schema(description = "状态：0禁用，1启用")
    @NotNull(message = "请选择状态")
    @Min(value = 0, message = "状态不正确")
    @Max(value = 1, message = "状态不正确")
    private Integer status;

    @Schema(description = "生效日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startTime;

    @Schema(description = "失效日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endTime;
}
