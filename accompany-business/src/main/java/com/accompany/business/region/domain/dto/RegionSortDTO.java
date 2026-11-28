package com.accompany.business.region.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.Data;

/**
 * 地区批量排序入参
 *
 * @author accompany
 */
@Data
@Schema(description = "地区批量排序入参")
public class RegionSortDTO {

    @Schema(description = "排序项列表")
    @NotEmpty(message = "没有需要保存的排序")
    @Valid
    private List<@NotNull(message = "排序数据不能为空") Item> items;

    @Data
    @Schema(description = "地区排序项")
    public static class Item {

        @Schema(description = "地区ID")
        @NotNull(message = "地区ID不能为空")
        private Long id;

        @Schema(description = "排序")
        @NotNull(message = "排序不能为空")
        @Min(value = 0, message = "排序必须为非负整数")
        private Integer sortNum;
    }
}
