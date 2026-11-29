package com.accompany.business.bookingnotice.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 预订须知
 *
 * @author accompany
 */
@Data
@Accessors(chain = true)
@TableName("service_reservation_notice")
public class BookingNotice implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /** 预订须知名称 */
    private String name;

    /** 预约时间说明 */
    private String appointmentTime;

    /** 接单时间说明 */
    private String acceptOrderTime;

    /** 服务说明（Markdown） */
    private String serviceDesc;

    /** 服务内容（Markdown） */
    private String serviceContent;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    /** 逻辑删除：0 否，1 是 */
    private Integer deleted;
}
