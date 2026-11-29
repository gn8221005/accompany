package com.accompany.business.feedback.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 建议反馈
 *
 * @author gn
 * @since 2026-08-16
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("feedback")
public class Feedback implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 建议类型：1功能建议，2问题反馈，3服务投诉，4其它 */
    private Integer type;

    /** 联系号码（手机号或微信号） */
    private String contactNumber;

    /** 反馈内容 */
    private String content;

    /** 反馈图片，JSON数组字符串 */
    private String feedbackImages;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    /** 逻辑删除：0否，1是 */
    private Integer deleted;
}
