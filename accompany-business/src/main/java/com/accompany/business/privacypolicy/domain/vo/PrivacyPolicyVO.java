package com.accompany.business.privacypolicy.domain.vo;

import com.accompany.business.privacypolicy.domain.entity.PrivacyPolicy;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 隐私政策展示对象
 *
 * @author accompany
 */
@Data
@Schema(description = "隐私政策展示对象")
public class PrivacyPolicyVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "协议ID")
    private Long id;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "Markdown内容")
    private String content;

    @Schema(description = "所属端：1用户端，2陪诊端")
    private Integer belongTo;

    @Schema(description = "协议类型：1用户协议，2隐私协议")
    private Integer protocolType;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    public static PrivacyPolicyVO from(PrivacyPolicy policy) {
        PrivacyPolicyVO vo = new PrivacyPolicyVO();
        vo.setId(policy.getId());
        vo.setTitle(policy.getTitle());
        vo.setContent(policy.getContent());
        vo.setBelongTo(policy.getBelongTo());
        vo.setProtocolType(policy.getProtocolType());
        vo.setCreateTime(policy.getCreateTime());
        vo.setUpdateTime(policy.getUpdateTime());
        return vo;
    }
}
