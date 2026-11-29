package com.accompany.business.hospitalitem.domain.vo;

import com.accompany.business.item.domain.entity.Item;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import lombok.Data;

/**
 * 医院服务项目配置选项
 *
 * @author accompany
 */
@Data
@Schema(description = "医院服务项目配置选项")
public class HospitalItemOptionVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "服务项目ID")
    private Long itemId;

    @Schema(description = "服务名称")
    private String itemName;

    @Schema(description = "服务图片地址")
    private String itemAvatar;

    @Schema(description = "服务描述")
    private String itemDescription;

    @Schema(description = "该医院是否支持")
    private Boolean enabled;

    @Schema(description = "价格，单位：分；未配置时为空")
    private Integer price;

    public static HospitalItemOptionVO from(Item item, Integer price) {
        HospitalItemOptionVO vo = new HospitalItemOptionVO();
        vo.setItemId(item.getId());
        vo.setItemName(item.getName());
        vo.setItemAvatar(item.getAvatar());
        vo.setItemDescription(item.getDescription());
        vo.setEnabled(price != null);
        vo.setPrice(price);
        return vo;
    }
}
