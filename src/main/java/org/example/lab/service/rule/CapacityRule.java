package org.example.lab.service.rule;

import org.example.lab.common.exception.BusinessException;
import org.springframework.stereotype.Component;

/**
 * 容量校验规则：已占用人数 + 本次申请人数不得超过实验室额定容量。
 *
 * @author 课设
 */
@Component
public class CapacityRule implements ApplyRule {

    @Override
    public void validate(ApplyContext context) {
        int occupied = context.getOccupied();
        int capacity = context.getLab().getCapacity();
        if (occupied + context.getAttendCount() > capacity) {
            throw new BusinessException("该时段容量不足（已约 " + occupied + "/" + capacity +
                    " 人），可选择加入候补排队");
        }
    }
}
