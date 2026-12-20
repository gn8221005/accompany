package com.accompany.business.platformuser.service;

import com.accompany.business.order.domain.vo.OrderVO;
import com.accompany.business.platformuser.domain.dto.PlatformUserDTO;
import com.accompany.business.platformuser.domain.dto.PlatformUserQuery;
import com.accompany.business.platformuser.domain.entity.PlatformUser;
import com.accompany.business.platformuser.domain.vo.PlatformUserDetailVO;
import com.accompany.business.platformuser.domain.vo.PlatformUserVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 平台用户服务
 *
 * @author accompany
 */
public interface PlatformUserService extends IService<PlatformUser> {

    /**
     * 管理端平台用户分页
     */
    IPage<PlatformUserVO> page(PlatformUserQuery query);

    /**
     * 管理端平台用户详情
     */
    PlatformUserDetailVO getDetail(Long id);

    /**
     * 编辑回显资料
     */
    PlatformUserDTO getUpdateInfo(Long id);

    /**
     * 修改用户资料
     */
    void update(Long id, PlatformUserDTO dto);

    /**
     * 删除用户
     */
    void remove(Long id);

    /**
     * 用户最近订单
     */
    List<OrderVO> listRecentOrders(Long id);
}
