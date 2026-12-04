package org.example.lab.service;

import org.example.lab.pojo.entity.Waitlist;

import java.util.List;

/**
 * 候补排队服务接口：约满后排队，有名额时按排队序号递补。
 *
 * @author 课设
 */
public interface WaitlistService {

    /**
     * 加入候补队列。
     */
    Waitlist join(Integer userId, Integer labId, Integer slotId,
                  Integer attendCount, String equipNeed);

    /**
     * 尝试为某时段递补首位有容量的候补者；有名额递补成功返回 true。
     */
    boolean tryPromote(Integer slotId);

    /**
     * 查询某时段候补队列。
     */
    List<Waitlist> listWaiting(Integer slotId);
}
