package com.accompany.business.region.domain.dto;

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
public class RegionSortDTO {

    @NotEmpty(message = "没有需要保存的排序")
    @Valid
    private List<@NotNull(message = "排序数据不能为空") Item> items;

    @Data
    public static class Item {

        @NotNull(message = "地区ID不能为空")
        private Long id;

        @NotNull(message = "排序不能为空")
        @Min(value = 0, message = "排序必须为非负整数")
        private Integer sortNum;
    }
}
