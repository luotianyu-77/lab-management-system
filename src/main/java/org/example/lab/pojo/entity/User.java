package org.example.lab.pojo.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 系统用户：学生(STUDENT) / 管理员(ADMIN)。
 *
 * @author 课设
 */
@Data
public class User {

    /** 用户ID */
    private Integer userId;

    /** 登录名 */
    private String username;

    /** 登录密码 */
    private String password;

    /** 姓名 */
    private String realName;

    /** 角色：STUDENT / ADMIN */
    private String role;

    /** 信用分：初始 100 */
    private Integer creditScore;

    /** 状态：1 启用 0 停用 */
    private Integer status;

    /** 创建时间 */
    private LocalDateTime createTime;
}
