package com.accompany.business.feedback.service.impl;

import cn.hutool.json.JSONUtil;
import com.accompany.business.feedback.domain.dto.FeedbackQuery;
import com.accompany.business.feedback.domain.entity.Feedback;
import com.accompany.business.feedback.domain.vo.FeedbackVO;
import com.accompany.business.feedback.mapper.FeedbackMapper;
import com.accompany.business.feedback.service.FeedbackService;
import com.accompany.common.exception.ServiceException;
import com.accompany.common.utils.StringUtils;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 反馈服务实现
 *
 * @author accompany
 */
@Slf4j
@Service
public class FeedbackServiceImpl extends ServiceImpl<FeedbackMapper, Feedback> implements FeedbackService {

    @Override
    public IPage<FeedbackVO> page(FeedbackQuery query) {
        Page<Feedback> page = new Page<>(query.getPageNum(), query.getPageSize());
        return lambdaQuery()
                .in(query.getTypeList() != null && !query.getTypeList().isEmpty(),
                        Feedback::getType, query.getTypeList())
                .ge(query.getBeginTime() != null, Feedback::getCreateTime,
                        query.getBeginTime() == null ? null : query.getBeginTime().atStartOfDay())
                .lt(query.getEndTime() != null, Feedback::getCreateTime,
                        query.getEndTime() == null ? null : query.getEndTime().plusDays(1).atStartOfDay())
                .orderByDesc(Feedback::getCreateTime)
                .orderByDesc(Feedback::getId)
                .page(page)
                .convert(feedback -> toVO(feedback, true));
    }

    @Override
    public FeedbackVO get(Long id) {
        Feedback feedback = getById(id);
        if (feedback == null) {
            throw new ServiceException("反馈不存在");
        }
        return toVO(feedback, false);
    }

    @Override
    public void remove(List<Long> ids) {
        removeByIds(ids);
    }

    private FeedbackVO toVO(Feedback feedback, boolean maskContact) {
        FeedbackVO vo = new FeedbackVO();
        vo.setId(feedback.getId());
        vo.setType(feedback.getType());
        vo.setContactNumber(maskContact ? maskPhone(feedback.getContactNumber()) : feedback.getContactNumber());
        vo.setContent(feedback.getContent());
        vo.setImgUrls(parseImages(feedback.getFeedbackImages()));
        vo.setCreateTime(feedback.getCreateTime());
        vo.setUpdateTime(feedback.getUpdateTime());
        return vo;
    }

    /**
     * 列表中的手机号脱敏，微信号等非手机号原样展示
     */
    private String maskPhone(String contactNumber) {
        if (StringUtils.isBlank(contactNumber)) {
            return contactNumber;
        }
        if (contactNumber.matches("^1[3-9]\\d{9}$")) {
            return contactNumber.substring(0, 3) + "****" + contactNumber.substring(7);
        }
        return contactNumber;
    }

    /**
     * feedback_images 是 JSON 数组；历史脏数据解析失败时按无图处理
     */
    private List<String> parseImages(String feedbackImages) {
        if (StringUtils.isBlank(feedbackImages)) {
            return List.of();
        }
        try {
            return JSONUtil.toList(feedbackImages, String.class);
        } catch (Exception e) {
            log.warn("解析反馈图片失败，feedbackImages：{}", feedbackImages);
            return List.of();
        }
    }
}
