package org.example.lab.service.impl;

import org.example.lab.service.UserService;
import org.example.lab.service.AuditService;
import org.example.lab.service.MessageService;
import org.example.lab.service.CheckinService;
import org.example.lab.service.ApplyService;
import org.example.lab.service.ApprovalService;
import org.example.lab.service.DamageService;
import org.example.lab.service.ReportService;
import org.example.lab.service.WaitlistService;

import org.example.lab.service.LabService;

import org.example.lab.mapper.impl.ApplyMapper;
import org.example.lab.mapper.impl.EquipmentMapper;
import org.example.lab.mapper.impl.LabMapper;
import org.example.lab.mapper.impl.TimeSlotMapper;
import org.example.lab.pojo.entity.Equipment;
import org.example.lab.pojo.entity.Lab;
import org.example.lab.pojo.entity.TimeSlot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

/**
 * 实验室与时段服务：档案、设备、开放时段与占用情况查询。
 *
 * @author 课设
 */
@Service
public class LabServiceImpl implements LabService {

    @Autowired
    private LabMapper labDao;

    @Autowired
    private EquipmentMapper equipmentDao;

    @Autowired
    private TimeSlotMapper timeSlotDao;

    @Autowired
    private ApplyMapper applyDao;

    /**
     * 全部实验室。
     */
    public List<Lab> listLabs() {
        return labDao.findAll();
    }

    public Lab getLab(Integer labId) {
        return labDao.findById(labId);
    }

    /**
     * 某实验室的在用设备。
     */
    public List<Equipment> listEquipment(Integer labId) {
        return equipmentDao.findByLabId(labId);
    }

    /**
     * 某天的开放时段列表。
     */
    public List<TimeSlot> listSlotsByDate(LocalDate date) {
        return timeSlotDao.findByDate(date);
    }

    public TimeSlot getSlot(Integer slotId) {
        return timeSlotDao.findById(slotId);
    }

    /**
     * 某时段已被占用的人数（已通过 + 已签到）。
     */
    public int occupiedCount(Integer slotId) {
        return applyDao.countOccupiedBySlot(slotId);
    }
}
