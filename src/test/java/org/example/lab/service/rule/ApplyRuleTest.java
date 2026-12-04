package org.example.lab.service.rule;

import org.example.lab.common.exception.BusinessException;
import org.example.lab.pojo.entity.Lab;
import org.example.lab.pojo.entity.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * 申请校验规则单元测试：信用分、冲突、容量三条规则。
 *
 * @author 课设
 */
class ApplyRuleTest {

    private ApplyContext context(int creditScore, boolean conflict, int occupied,
                                 int attendCount, int capacity) {
        User user = new User();
        user.setCreditScore(creditScore);
        Lab lab = new Lab();
        lab.setCapacity(capacity);

        ApplyContext context = new ApplyContext();
        context.setUser(user);
        context.setLab(lab);
        context.setAttendCount(attendCount);
        context.setOccupied(occupied);
        context.setUserActiveExists(conflict);
        return context;
    }

    @Test
    void creditPassWhenScoreEnough() {
        assertDoesNotThrow(() -> new CreditRule().validate(context(100, false, 0, 5, 30)));
    }

    @Test
    void creditRejectWhenScoreLow() {
        assertThrows(BusinessException.class,
                () -> new CreditRule().validate(context(50, false, 0, 5, 30)));
    }

    @Test
    void conflictRejectWhenAlreadyApplied() {
        assertThrows(BusinessException.class,
                () -> new ConflictRule().validate(context(100, true, 0, 5, 30)));
    }

    @Test
    void capacityPassWhenEnoughRoom() {
        assertDoesNotThrow(() -> new CapacityRule().validate(context(100, false, 20, 10, 30)));
    }

    @Test
    void capacityRejectWhenExceed() {
        assertThrows(BusinessException.class,
                () -> new CapacityRule().validate(context(100, false, 25, 10, 30)));
    }
}
