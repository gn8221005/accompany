package com.accompany.business.platformuser.service.impl;

import com.accompany.business.order.domain.vo.OrderVO;
import com.accompany.business.order.service.OrderService;
import com.accompany.business.platformuser.domain.dto.PlatformUserDTO;
import com.accompany.business.platformuser.domain.dto.PlatformUserQuery;
import com.accompany.business.platformuser.domain.entity.PlatformUser;
import com.accompany.business.platformuser.domain.vo.PlatformUserDetailVO;
import com.accompany.business.platformuser.domain.vo.PlatformUserVO;
import com.accompany.business.platformuser.mapper.PlatformUserMapper;
import com.accompany.business.platformuser.service.PlatformUserService;
import com.accompany.common.exception.ServiceException;
import com.accompany.common.utils.MaskUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 平台用户服务实现
 *
 * @author accompany
 */
@Service
@RequiredArgsConstructor
public class PlatformUserServiceImpl extends ServiceImpl<PlatformUserMapper, PlatformUser>
        implements PlatformUserService {

    private final OrderService orderService;

    @Override
    public IPage<PlatformUserVO> page(PlatformUserQuery query) {
        Page<PlatformUser> userPage = lambdaQuery()
                .like(StringUtils.hasText(query.getUsername()), PlatformUser::getUsername, query.getUsername())
                .ge(query.getBeginTime() != null, PlatformUser::getCreateTime, query.getBeginTime())
                .lt(query.getEndTime() != null, PlatformUser::getCreateTime,
                        query.getEndTime() == null ? null : query.getEndTime().plusDays(1))
                .orderByDesc(PlatformUser::getCreateTime)
                .page(new Page<>(query.getPageNum(), query.getPageSize()));
        return userPage.convert(user -> {
            PlatformUserVO vo = PlatformUserVO.from(user);
            vo.setPhone(MaskUtils.phone(user.getPhone()));
            return vo;
        });
    }

    @Override
    public PlatformUserDetailVO getDetail(Long id) {
        return PlatformUserDetailVO.from(getExistingUser(id));
    }

    @Override
    public PlatformUserDTO getUpdateInfo(Long id) {
        PlatformUser user = getExistingUser(id);
        PlatformUserDTO dto = new PlatformUserDTO();
        dto.setAvatar(user.getAvatar());
        dto.setUsername(user.getUsername());
        return dto;
    }

    @Override
    public void update(Long id, PlatformUserDTO dto) {
        getExistingUser(id);
        if (lambdaQuery()
                .eq(PlatformUser::getUsername, dto.getUsername().trim())
                .ne(PlatformUser::getId, id)
                .exists()) {
            throw new ServiceException("用户名已存在");
        }
        lambdaUpdate()
                .eq(PlatformUser::getId, id)
                .set(PlatformUser::getAvatar, dto.getAvatar())
                .set(PlatformUser::getUsername, dto.getUsername().trim())
                .set(PlatformUser::getUpdateTime, LocalDateTime.now())
                .update();
    }

    @Override
    public void remove(Long id) {
        getExistingUser(id);
        removeById(id);
    }

    @Override
    public List<OrderVO> listRecentOrders(Long id) {
        return orderService.listRecentByUserId(id, 3);
    }

    private PlatformUser getExistingUser(Long id) {
        PlatformUser user = getById(id);
        if (user == null) {
            throw new ServiceException("平台用户不存在");
        }
        return user;
    }
}
