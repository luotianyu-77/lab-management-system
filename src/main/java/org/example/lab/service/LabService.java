package org.example.lab.service;

import org.example.lab.pojo.entity.Equipment;
import org.example.lab.pojo.entity.Lab;
import org.example.lab.pojo.entity.TimeSlot;

import java.time.LocalDate;
import java.util.List;

/**
 * 实验室与时段服务接口：档案、设备、开放时段与占用情况查询。
 *
 * @author 课设
 */
public interface LabService {

    /**
     * 全部实验室。
     */
    List<Lab> listLabs();

    Lab getLab(Integer labId);

    /**
     * 某实验室的在用设备。
     */
    List<Equipment> listEquipment(Integer labId);

    /**
     * 某天的开放时段列表。
     */
    List<TimeSlot> listSlotsByDate(LocalDate date);

    TimeSlot getSlot(Integer slotId);

    /**
     * 某时段已被占用的人数（已通过 + 已签到）。
     */
    int occupiedCount(Integer slotId);
}
