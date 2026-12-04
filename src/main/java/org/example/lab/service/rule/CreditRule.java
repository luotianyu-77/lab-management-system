package org.example.lab.service.rule;

import org.example.lab.common.exception.BusinessException;
import org.example.lab.service.UserService;
import org.springframework.stereotype.Component;

/**
 * 信用分校验规则：信用分低于阈值不允许预约。
 *
 * @author 课设
 */
@Component
public class CreditRule implements ApplyRule {

    @Override
    public void validate(ApplyContext context) {
        if (context.getUser().getCreditScore() < UserService.CREDIT_LIMIT) {
            throw new BusinessException("信用分低于 " + UserService.CREDIT_LIMIT + "，暂不能预约，请先维护信用");
        }
    }
}
