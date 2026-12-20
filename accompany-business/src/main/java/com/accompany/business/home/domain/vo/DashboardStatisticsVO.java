package com.accompany.business.home.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 管理端首页统计
 *
 * @author accompany
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "管理端首页统计")
public class DashboardStatisticsVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "总订单数")
    private Long totalOrderCount;

    @Schema(description = "待处理申请数")
    private Long pendingApplyCount;

    @Schema(description = "陪诊师总数")
    private Long totalAttendantCount;

    @Schema(description = "平台用户数")
    private Long totalPlatformUserCount;

    @Schema(description = "合作医院数")
    private Long totalHospitalCount;

    @Schema(description = "服务项目数")
    private Long totalItemCount;

    @Schema(description = "待处理提现数")
    private Long pendingWithdrawCount;

    @Schema(description = "每日订单数")
    private List<Long> recentOrderCountList;

    @Schema(description = "每日订单支付金额（分）")
    private List<Long> recentOrderAmountList;

    @Schema(description = "各订单状态数量")
    private Map<Integer, Long> orderStatusCountMap;

    @Schema(description = "日期标签")
    private List<String> dateList;
}
