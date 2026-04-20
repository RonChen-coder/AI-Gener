DROP TABLE IF EXISTS teacher;

CREATE TABLE teacher (
  id bigint NOT NULL AUTO_INCREMENT,
  username varchar(50) NOT NULL,
  password varchar(255) NOT NULL,
  name varchar(100) NOT NULL,
  phone varchar(20) DEFAULT NULL,
  create_time datetime DEFAULT NULL,
  update_time datetime DEFAULT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='教师表';

DROP TABLE IF EXISTS student;

CREATE TABLE student (
  id bigint NOT NULL AUTO_INCREMENT,
  student_no varchar(50) NOT NULL,
  name varchar(100) NOT NULL,
  class_name varchar(100) NOT NULL,
  phone varchar(20) DEFAULT NULL,
  create_time datetime DEFAULT NULL,
  update_time datetime DEFAULT NULL,
  PRIMARY KEY (id),
  UNIQUE KEY uk_student_no (student_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生表';

DROP TABLE IF EXISTS sign_record;

CREATE TABLE sign_record (
  id bigint NOT NULL AUTO_INCREMENT,
  student_id bigint NOT NULL,
  student_no varchar(50) NOT NULL,
  student_name varchar(100) NOT NULL,
  class_name varchar(100) NOT NULL,
  sign_time datetime NOT NULL,
  status varchar(20) NOT NULL,
  operator_id bigint DEFAULT NULL,
  operator_name varchar(100) DEFAULT NULL,
  remark varchar(500) DEFAULT NULL,
  create_time datetime DEFAULT NULL,
  update_time datetime DEFAULT NULL,
  PRIMARY KEY (id),
  KEY idx_student_id (student_id),
  KEY idx_student_no (student_no),
  KEY idx_sign_time (sign_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='签到记录表';
