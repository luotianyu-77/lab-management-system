package org.example.lab.service;

import java.util.List;
import java.util.Map;

/**
 * 统计报表服务接口：实验室使用率、申请状态分布、损坏登记统计。
 * 结果在内存中基于集合聚合，体现数据结构的使用。
 *
 * @author 课设
 */
public interface ReportService {

    /**
     * 各实验室使用率：已通过 + 已签到人数 / 额定容量。
     *
     * @return 每行包含 labName、capacity、usedCount、usageRate(百分比)
     */
    List<Map<String, Object>> labUsage();

    /**
     * 申请状态分布计数。
     */
    Map<String, Long> applyStatusStat();

    /**
     * 损坏/异常登记按处理状态计数。
     */
    Map<String, Long> damageStat();
}
