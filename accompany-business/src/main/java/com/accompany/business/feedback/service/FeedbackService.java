package com.accompany.business.feedback.service;

import com.accompany.business.feedback.domain.dto.FeedbackQuery;
import com.accompany.business.feedback.domain.entity.Feedback;
import com.accompany.business.feedback.domain.vo.FeedbackVO;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import java.util.List;

/**
 * 反馈服务
 *
 * @author accompany
 */
public interface FeedbackService extends IService<Feedback> {

    IPage<FeedbackVO> page(FeedbackQuery query);

    FeedbackVO get(Long id);

    void remove(List<Long> ids);
}
