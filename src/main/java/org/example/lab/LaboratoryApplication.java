package org.example.lab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 实验室使用管理系统启动类。
 * <p>
 * Spring Boot 仅作为容器与依赖管理外壳：负责装配数据源、JdbcTemplate 与各层 Bean；
 * 业务 SQL 全部手写，不使用 JPA / MyBatis 等 ORM 框架。
 * </p>
 *
 * @author 课设
 */
@SpringBootApplication
@EnableScheduling
public class LaboratoryApplication {

    public static void main(String[] args) {
        SpringApplication.run(LaboratoryApplication.class, args);
    }
}
