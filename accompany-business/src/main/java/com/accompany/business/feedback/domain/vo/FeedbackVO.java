package com.accompany.business.feedback.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

/**
 * 反馈展示对象
 *
 * @author accompany
 */
@Data
@Schema(description = "反馈展示对象")
public class FeedbackVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "反馈ID")
    private Long id;

    @Schema(description = "反馈类型：1功能建议，2问题反馈，3服务投诉，4其它")
    private Integer type;

    @Schema(description = "联系号码；列表脱敏，详情不脱敏")
    private String contactNumber;

    @Schema(description = "反馈内容")
    private String content;

    @Schema(description = "反馈图片")
    private List<String> imgUrls;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
