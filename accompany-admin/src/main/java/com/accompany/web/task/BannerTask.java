package com.accompany.web.task;

import com.accompany.business.banner.service.BannerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 轮播图状态定时任务
 *
 * @author accompany
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class BannerTask {

    private final BannerService bannerService;

    /**
     * 每天凌晨刷新轮播图状态：不在有效期内的禁用，有效期内且开启自动启用的启用。
     */
    @Scheduled(cron = "0 0 0 * * *")
    public void refreshBannerStatus() {
        log.info("开始执行轮播图状态定时任务");
        bannerService.refreshAutoStatus();
        log.info("轮播图状态定时任务执行完成");
    }
}
