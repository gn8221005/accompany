package com.accompany.common.core.domain;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 带数据权限的单条记录查询参数。
 * <p>
 * 需要按部门隔离的单条详情/写操作，用它作为 Service 的第一个参数，
 * 由 {@code @DataScope} 切面写入 {@code params.dataScope}，Mapper XML 再拼接过滤条件。
 *
 * @author accompany
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ScopedIdQuery extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long id;

    public ScopedIdQuery() {
    }

    public ScopedIdQuery(Long id) {
        this.id = id;
    }
}
