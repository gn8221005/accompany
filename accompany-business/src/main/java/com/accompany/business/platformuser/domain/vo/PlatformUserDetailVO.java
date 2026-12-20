package com.accompany.business.platformuser.domain.vo;

import com.accompany.business.platformuser.domain.entity.PlatformUser;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * 管理端平台用户详情
 *
 * @author accompany
 */
@Data
@Schema(description = "管理端平台用户详情")
public class PlatformUserDetailVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "用户ID")
    private Long id;

    @Schema(description = "头像地址")
    private String avatar;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "账号")
    private String account;

    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "性别：-1未知、0女、1男")
    private Integer sex;

    @Schema(description = "年龄")
    private Integer age;

    @Schema(description = "注册时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    public static PlatformUserDetailVO from(PlatformUser user) {
        PlatformUserDetailVO vo = new PlatformUserDetailVO();
        vo.setId(user.getId());
        vo.setAvatar(user.getAvatar());
        vo.setUsername(user.getUsername());
        vo.setAccount(user.getAccount());
        vo.setPhone(user.getPhone());
        vo.setSex(user.getSex());
        vo.setAge(user.getAge());
        vo.setCreateTime(user.getCreateTime());
        return vo;
    }
}
