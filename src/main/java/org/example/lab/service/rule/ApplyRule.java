package org.example.lab.service.rule;

/**
 * 申请校验规则接口（策略模式）。
 * <p>
 * 每种校验实现一个规则类，业务层按顺序执行规则链；新增校验只需新增实现类，
 * 不改动原有规则代码。
 * </p>
 *
 * @author 课设
 */
public interface ApplyRule {

    /**
     * 校验申请上下文，不合法时抛出 {@link org.example.lab.common.exception.BusinessException}。
     */
    void validate(ApplyContext context);
}
