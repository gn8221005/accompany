package com.accompany.business.privacypolicy.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 隐私政策/用户协议
 *
 * @author gn
 * @since 2026-08-16
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("privacy_policy")
public class PrivacyPolicy implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 标题 */
    private String title;

    /** Markdown内容 */
    private String content;

    /** 所属端：1用户端，2陪诊端 */
    private Integer belongTo;

    /** 协议类型：1用户协议，2隐私协议 */
    private Integer protocolType;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    /** 逻辑删除：0否，1是 */
    private Integer deleted;
}
