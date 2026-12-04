package org.example.lab.service.rule;

import org.example.lab.common.exception.BusinessException;
import org.springframework.stereotype.Component;

/**
 * 冲突校验规则：同一用户同一时段不得重复提交有效申请。
 *
 * @author 课设
 */
@Component
public class ConflictRule implements ApplyRule {

    @Override
    public void validate(ApplyContext context) {
        if (context.isUserActiveExists()) {
            throw new BusinessException("您在该时段已有有效申请，请勿重复提交");
        }
    }
}
