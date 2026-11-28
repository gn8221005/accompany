package com.accompany.business.hospital.domain.entity;

import com.accompany.business.hospital.domain.enums.HospitalLevelEnum;
import com.accompany.business.hospital.domain.enums.HospitalTypeEnum;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 医院
 *
 * @author accompany
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("hospital")
public class Hospital implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private String avatar;

    private String name;

    private HospitalLevelEnum level;

    private HospitalTypeEnum type;

    private String introduction;

    private String address;

    private BigDecimal longitude;

    private BigDecimal latitude;

    private Long cityId;

    private Long deptId;

    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    private Integer deleted;
}
