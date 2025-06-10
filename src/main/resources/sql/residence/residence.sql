DROP TABLE IF EXISTS residence_student;

# 기숙사생
CREATE TABLE residence_student
(
    id                 INT PRIMARY KEY AUTO_INCREMENT,
    student_id         INT,
    room_assignment_id INT,
    created_at         DATETIME
);

DROP TABLE IF EXISTS residence_building;

# 생활관 건물
CREATE TABLE residence_building
(
    id               INT PRIMARY KEY AUTO_INCREMENT,
    administrator_id INT,
    name             VARCHAR,
    address          VARCHAR,
    ground_floors    INT,
    basement_floors  INT,
    created_at       DATETIME
);

DROP TABLE IF EXISTS residence_building_image;

# 생활관 건물 이미지
CREATE TABLE residence_building_image
(
    id          INT PRIMARY KEY AUTO_INCREMENT,
    building_id INT,
    image_loc   VARCHAR,
    created_at  DATETIME
);

DROP TABLE IF EXISTS residence_room;

# 생활관 방
CREATE TABLE residence_room
(
    id           INT PRIMARY KEY AUTO_INCREMENT,
    building_id  INT,
    room_type_id INT,
    number       INT,
    floors       INT,
    created_at   DATETIME
);

DROP TABLE IF EXISTS residence_room_type;

# 생활관 방 종류
CREATE TABLE residence_room_type
(
    id           INT PRIMARY KEY AUTO_INCREMENT,
    capacity     INT,
    gender       VARCHAR,
    room_size    VARCHAR,
    room_content VARCHAR
);

# 생활관 방 종류 삽입
INSERT INTO residence_room_type (capacity, gender, room_size, room_content)
VALUES (1, 'M', null, null),
       (1, 'M', null, null),
       (1, 'M', null, null),
       (1, 'F', null, null),
       (2, 'F', null, null),
       (4, 'F', null, null);

DROP TABLE IF EXISTS residence_room_type_image;

# 생활관 방 종류 이미지
CREATE TABLE residence_room_type_image
(
    id           INT PRIMARY KEY AUTO_INCREMENT,
    room_type_id INT,
    image_loc    VARCHAR,
    created_at   DATETIME
);

DROP TABLE IF EXISTS residence_application_schedule;

# 생활관 모집 일정
CREATE TABLE residence_application_schedule
(
    id                           INT PRIMARY KEY AUTO_INCREMENT,
    year                         INT,
    term                         VARCHAR,
    name                         VARCHAR,
    stay_startdate               DATETIME,
    stay_enddate                 DATETIME,
    application_startdate        DATETIME,
    application_enddate          DATETIME,
    cancel_stay_startdate        DATETIME,
    cancel_stay_enddate          DATETIME,
    application_result_startdate DATETIME,
    application_result_enddate   DATETIME,
    assignment_result_startdate  DATETIME,
    assignment_result_enddate    DATETIME,
    created_at                   DATETIME
);

DROP TABLE IF EXISTS residence_application;

# 생활관 입사 신청
CREATE TABLE residence_application
(
    id                  INT PRIMARY KEY AUTO_INCREMENT,
    student_id          INT,
    application_room_id INT,
    address             VARCHAR,
    requirement         VARCHAR,
    application_status  VARCHAR,
    application_passed  VARCHAR,
    gpa                 DOUBLE,
    gpa_score           INT,
    distance            DOUBLE,
    distance_score      INT,
    created_at          DATETIME
);

DROP TABLE IF EXISTS residence_application_cancel;

# 생활관 입사 신청 취소
CREATE TABLE residence_application_cancel
(
    id             INT PRIMARY KEY AUTO_INCREMENT,
    application_id INT,
    status         VARCHAR,
    reason         VARCHAR,
    created_at     DATETIME
);

DROP TABLE IF EXISTS residence_payment_history;

# 생활관비 납부 내역
CREATE TABLE residence_payment_history
(
    id             INT PRIMARY KEY AUTO_INCREMENT,
    application_id INT,
    paid           VARCHAR,
    created_at     DATETIME
);

DROP TABLE IF EXISTS residence_application_room;

# 생활관 방 모집
CREATE TABLE residence_application_room
(
    id                      INT PRIMARY KEY AUTO_INCREMENT,
    room_type_id            INT,
    application_schedule_id INT,
    capacity                INT,
    gender                  VARCHAR,
    fee                     INT
);

DROP TABLE IF EXISTS residence_room_assignment;

# 생활관 방 배정
CREATE TABLE residence_room_assignment
(
    id             INT PRIMARY KEY AUTO_INCREMENT,
    room_id        INT,
    application_id INT,
    check_in       DATETIME,
    check_out      DATETIME
);