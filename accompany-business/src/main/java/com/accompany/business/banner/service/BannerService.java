package com.accompany.business.banner.service;

import com.accompany.business.banner.domain.dto.BannerDTO;
import com.accompany.business.banner.domain.dto.BannerQuery;
import com.accompany.business.banner.domain.entity.Banner;
import com.accompany.business.banner.domain.vo.BannerVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 轮播图服务
 *
 * @author accompany
 */
public interface BannerService extends IService<Banner> {

    IPage<BannerVO> page(BannerQuery query);

    BannerVO get(Long id);

    void insert(BannerDTO dto);

    void update(Long id, BannerDTO dto);

    /**
     * 启用/禁用轮播图
     */
    void changeStatus(Long id, Integer status);

    /**
     * 开启/关闭有效期内自动启用
     */
    void autoEnable(Long id, Integer autoEnable);

    void remove(List<Long> ids);

    /**
     * 每日刷新有效期内自动启用的轮播图状态
     */
    void refreshAutoStatus();
}
