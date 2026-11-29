package com.accompany.business.item.service;

import com.accompany.business.item.domain.dto.ItemDTO;
import com.accompany.business.item.domain.dto.ItemQuery;
import com.accompany.business.item.domain.entity.Item;
import com.accompany.business.item.domain.vo.ItemDetailVO;
import com.accompany.business.item.domain.vo.ItemVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 服务信息服务
 *
 * @author accompany
 */
public interface ItemService extends IService<Item> {

    IPage<ItemVO> page(ItemQuery query);

    ItemDetailVO get(Long id);

    /**
     * 统计引用指定预订须知的服务信息数量（未删除）
     */
    long countByNoticeId(Long noticeId);

    void insert(ItemDTO dto);

    void update(Long id, ItemDTO dto);

    void remove(Long id);
}
