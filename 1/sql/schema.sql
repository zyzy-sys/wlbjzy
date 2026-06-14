CREATE DATABASE IF NOT EXISTS drone_mgmt DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE drone_mgmt;

-- 无人机设备
DROP TABLE IF EXISTS t_drone;
CREATE TABLE t_drone (
    id              BIGINT       NOT NULL AUTO_INCREMENT,
    sn              VARCHAR(64)  NOT NULL COMMENT '设备序列号',
    model           VARCHAR(64)  NOT NULL COMMENT '型号',
    brand           VARCHAR(64)  DEFAULT NULL COMMENT '品牌',
    status          TINYINT      NOT NULL DEFAULT 0 COMMENT '0空闲 1任务中 2维护 3离线',
    battery_percent INT          DEFAULT 100 COMMENT '电量百分比',
    max_flight_min  INT          DEFAULT 30 COMMENT '最大续航(分钟)',
    location        VARCHAR(128) DEFAULT NULL COMMENT '当前位置',
    deleted         TINYINT      NOT NULL DEFAULT 0,
    create_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_sn (sn)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='无人机';

-- 飞手
DROP TABLE IF EXISTS t_pilot;
CREATE TABLE t_pilot (
    id          BIGINT       NOT NULL AUTO_INCREMENT,
    name        VARCHAR(64)  NOT NULL,
    phone       VARCHAR(20)  NOT NULL,
    license_no  VARCHAR(64)  NOT NULL COMMENT '执照编号',
    level       TINYINT      NOT NULL DEFAULT 1 COMMENT '1初级 2中级 3高级',
    status      TINYINT      NOT NULL DEFAULT 1 COMMENT '0停用 1在岗',
    deleted     TINYINT      NOT NULL DEFAULT 0,
    create_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_license (license_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='飞手';

-- 飞行任务
DROP TABLE IF EXISTS t_flight_mission;
CREATE TABLE t_flight_mission (
    id           BIGINT       NOT NULL AUTO_INCREMENT,
    mission_no   VARCHAR(32)  NOT NULL COMMENT '任务编号',
    drone_id     BIGINT       NOT NULL,
    pilot_id     BIGINT       NOT NULL,
    title        VARCHAR(128) NOT NULL,
    area         VARCHAR(255) DEFAULT NULL COMMENT '作业区域',
    plan_start   DATETIME     NOT NULL,
    plan_end     DATETIME     NOT NULL,
    status       TINYINT      NOT NULL DEFAULT 0 COMMENT '0待执行 1进行中 2已完成 3已取消',
    remark       VARCHAR(255) DEFAULT NULL,
    deleted      TINYINT      NOT NULL DEFAULT 0,
    create_time  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_mission_no (mission_no),
    KEY idx_drone (drone_id),
    KEY idx_pilot (pilot_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='飞行任务';

INSERT INTO t_drone (sn, model, brand, status, battery_percent, max_flight_min, location) VALUES
('DJI-M300-001', 'M300 RTK', 'DJI', 0, 92, 55, '机库 A-01'),
('DJI-Mavic-002', 'Mavic 3E', 'DJI', 1, 78, 45, '巡检路段 B'),
('XAG-P100-003', 'P100 Pro', 'XAG', 2, 0, 40, '维修中心');

INSERT INTO t_pilot (name, phone, license_no, level, status) VALUES
('陈飞', '13900001001', 'UAV-2024-0001', 3, 1),
('刘航', '13900001002', 'UAV-2024-0002', 2, 1),
('赵翼', '13900001003', 'UAV-2024-0003', 1, 1);

INSERT INTO t_flight_mission (mission_no, drone_id, pilot_id, title, area, plan_start, plan_end, status) VALUES
('MSN20250605001', 2, 1, '输电线路巡检', '城东 110kV 线路', '2025-06-05 09:00:00', '2025-06-05 11:00:00', 1),
('MSN20250606001', 1, 2, '农田植保作业', '西郊示范田', '2025-06-06 14:00:00', '2025-06-06 16:30:00', 0);
