DROP TABLE IF EXISTS residence_building;

# 생활관 건물
CREATE TABLE residence_building
(
    id               INT PRIMARY KEY AUTO_INCREMENT,
    administrator_id INT,
    name             VARCHAR(100),
    address          VARCHAR(200),
    ground_floors    INT,
    basement_floors  INT,
    created_at       DATETIME DEFAULT NOW()
);

DROP TABLE IF EXISTS residence_building_image;

# 생활관 건물 이미지
CREATE TABLE residence_building_image
(
    id          INT PRIMARY KEY AUTO_INCREMENT,
    building_id INT,
    image_loc   VARCHAR(1000),
    created_at  DATETIME DEFAULT NOW()
);

DROP TABLE IF EXISTS residence_room;

# 생활관 방
CREATE TABLE residence_room
(
    id           INT PRIMARY KEY AUTO_INCREMENT,
    building_id  INT,
    room_type_id INT      DEFAULT 1,
    number       INT,
    floors       INT,
    created_at   DATETIME DEFAULT NOW(),

    UNIQUE (building_id, number) # 한 건물 내에서 방 번호는 고유해야 함
);

DROP TABLE IF EXISTS residence_room_type;

# 생활관 방 종류
CREATE TABLE residence_room_type
(
    id           INT PRIMARY KEY AUTO_INCREMENT,
    capacity     INT,
    gender       VARCHAR(1),
    room_size    VARCHAR(50),
    room_content VARCHAR(500),

    UNIQUE (capacity, gender) # 방 정원과 성별은 유일해야 함
);

# 생활관 방 종류 삽입
INSERT INTO residence_room_type (capacity, gender, room_size, room_content)
VALUES (0, null, null, null),
       (1, 'M', 24.50, '책상, 의자, 옷장, 조명 스탠드, 다리미, 드라이기'),
       (2, 'M', 49.80, '책상, 의자, 옷장, 조명 스탠드, 다리미, 드라이기, 프린터기'),
       (4, 'M', 99.50, '책상, 의자, 옷장, 조명 스탠드, 다리미, 드라이기, 프린터기, 개인 사물함, 신발장, 냉장고, 전자레인지'),
       (1, 'F', 24.50, '책상, 의자, 옷장, 조명 스탠드, 다리미, 드라이기'),
       (2, 'F', 49.80, '책상, 의자, 옷장, 조명 스탠드, 다리미, 드라이기, 프린터기'),
       (4, 'F', 99.50, '책상, 의자, 옷장, 조명 스탠드, 다리미, 드라이기, 프린터기, 개인 사물함, 신발장, 냉장고, 전자레인지');

DROP TABLE IF EXISTS residence_room_type_image;

# 생활관 방 종류 이미지
CREATE TABLE residence_room_type_image
(
    id           INT PRIMARY KEY AUTO_INCREMENT,
    room_type_id INT,
    image_loc    VARCHAR(1000),
    created_at   DATETIME DEFAULT NOW()
);

DROP TABLE IF EXISTS residence_application_schedule;

# 생활관 모집 일정
CREATE TABLE residence_application_schedule
(
    id                            INT PRIMARY KEY AUTO_INCREMENT,
    administrator_id              INT,
    year                          INT,
    term                          VARCHAR(50),
    name                          VARCHAR(200),
    stay_start_date               DATETIME,
    stay_end_date                 DATETIME,
    application_start_date        DATETIME,
    application_end_date          DATETIME,
    cancel_stay_start_date        DATETIME,
    cancel_stay_end_date          DATETIME,
    application_result_start_date DATETIME,
    application_result_end_date   DATETIME,
    assignment_result_start_date  DATETIME,
    assignment_result_end_date    DATETIME,
    created_at                    DATETIME DEFAULT NOW(),

    UNIQUE (year, term) # 특정 년도와 특정 학기는 유일해야함
);

DROP TABLE IF EXISTS residence_room_recruit;

# 생활관 방 모집
CREATE TABLE residence_room_recruit
(
    id                      INT PRIMARY KEY AUTO_INCREMENT,
    room_type_id            INT,
    application_schedule_id INT,
    capacity                INT,
    gender                  VARCHAR(1),
    fee                     INT,

    UNIQUE (room_type_id, application_schedule_id) # 방 종류와 모집 일정 조합은 고유해야 함
);

DROP TABLE IF EXISTS residence_application;

# 생활관 입사 신청
CREATE TABLE residence_application
(
    id                 INT PRIMARY KEY AUTO_INCREMENT,
    student_id         INT,
    room_recruit_id    INT,
    address            VARCHAR(200),
    requirement        VARCHAR(500),
    application_status VARCHAR(50) DEFAULT '서류미확인'
        CHECK (application_status in ('서류미확인', '서류확인', '서류부적합')),
    application_passed VARCHAR(50) DEFAULT '신청'
        CHECK (application_passed in ('신청', '합격', '불합격')),
    gpa                DOUBLE,
    gpa_score          INT         DEFAULT 0,
    distance           DOUBLE,
    distance_score     INT         DEFAULT 0,
    created_at         DATETIME    DEFAULT NOW(),

    UNIQUE (student_id, room_recruit_id) # 특정 모집 기간에 한 번만 신청가능
);

DROP TABLE IF EXISTS residence_application_cancel;

# 생활관 입사 신청 취소
CREATE TABLE residence_application_cancel
(
    id             INT PRIMARY KEY AUTO_INCREMENT,
    application_id INT,
    status         VARCHAR(100) DEFAULT '대기' CHECK (status in ('대기', '승인')),
    reason         VARCHAR(500),
    created_at     DATETIME     DEFAULT NOW(),

    UNIQUE (application_id)
);

DROP TABLE IF EXISTS residence_payment_history;

# 생활관 방 배정
CREATE TABLE residence_room_assignment
(
    id             INT PRIMARY KEY AUTO_INCREMENT,
    room_id        INT,
    application_id INT,
    check_in       DATETIME,
    check_out      DATETIME,
    created_at     DATETIME DEFAULT NOW(),

    UNIQUE (application_id) # 하나의 신청에 대해 한 번만 배정
);

DROP TABLE IF EXISTS residence_student;

# 생활관비 납부 내역
CREATE TABLE residence_payment_history
(
    id             INT PRIMARY KEY AUTO_INCREMENT,
    application_id INT,
    paid           VARCHAR(1) DEFAULT 'N' CHECK (paid in ('Y', 'N')),
    paid_at        DATETIME,
    tid            VARCHAR(200),
    amount         INT,

    UNIQUE (application_id)
);

DROP TABLE IF EXISTS residence_room_assignment;

# 기숙사생
# 최신 방 배정정보를 담는 테이블
CREATE TABLE residence_student
(
    id                 INT PRIMARY KEY AUTO_INCREMENT,
    student_id         INT,
    room_assignment_id INT,
    created_at         DATETIME DEFAULT NOW(),

    UNIQUE (student_id) # 삽입시 키 충돌이면 room_assignment_id만 업데이트
);
