package org.example.lab.task;

import org.example.lab.common.constant.Status;
import org.example.lab.mapper.impl.TimeSlotMapper;
import org.example.lab.pojo.entity.Apply;
import org.example.lab.pojo.entity.TimeSlot;
import org.example.lab.service.ApplyService;
import org.example.lab.service.CheckinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 逾期扫描后台任务（多线程加分点）。
 * <p>
 * 按固定延迟定时扫描所有「已通过」但未签到的申请：若时段结束时间已过，
 * 则标记为未赴约并扣减信用分。任务由 Spring 调度线程池执行，不阻塞控制台菜单。
 * </p>
 *
 * @author 课设
 */
@Component
public class OverdueScanTask {

    /** 扫描间隔：60 秒 */
    private static final long FIXED_DELAY = 60_000L;

    @Autowired
    private ApplyService applyService;

    @Autowired
    private CheckinService checkinService;

    @Autowired
    private TimeSlotMapper timeSlotDao;

    /**
     * 定时扫描逾期未签到申请。
     */
    @Scheduled(fixedDelay = FIXED_DELAY)
    public void scanAbsent() {
        List<Apply> approved = applyService.listByStatus(Status.APPLY_APPROVED);
        LocalDateTime now = LocalDateTime.now();
        for (Apply apply : approved) {
            TimeSlot slot = timeSlotDao.findById(apply.getSlotId());
            if (slot == null) {
                continue;
            }
            LocalDateTime endTime = LocalDateTime.of(slot.getSlotDate(), slot.getEndTime());
            if (now.isAfter(endTime)) {
                checkinService.markAbsent(apply);
            }
        }
    }
}
