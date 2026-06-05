package com.hr.ats.config;

import com.hr.ats.service.PositionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@Configuration
@EnableScheduling
public class PositionScheduler {

    private static final Logger log = LoggerFactory.getLogger(PositionScheduler.class);

    private final PositionService positionService;

    public PositionScheduler(PositionService positionService) {
        this.positionService = positionService;
    }

    /** 每小时检查一次过期岗位并自动关闭 */
    @Scheduled(fixedRate = 3600000)
    public void autoCloseExpired() {
        int closed = positionService.autoCloseExpiredPositions();
        if (closed > 0) {
            log.info("定时任务: 自动关闭 {} 个过期岗位", closed);
        }
    }
}
