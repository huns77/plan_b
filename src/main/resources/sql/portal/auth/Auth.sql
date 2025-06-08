drop table if exists ex_relation;

create table ex_relation
(
    id           int primary key auto_increment,
    account_name varchar(20),
    password     varchar(50),
    center       varchar(30),
    created_at   datetime default now()
);

insert into ex_relation (account_name, password, center)
values ('t001', '1111', 'job');

insert into ex_relation (account_name, password, center)
values ('t002', '1111', 'barrierFree');

insert into ex_relation (account_name, password, center)
values ('t003', '1111', 'internship');

insert into ex_relation (account_name, password, center)
values ('t004', '1111', 'residence');

insert into ex_relation (account_name, password, center)
values ('t005', '1111', 'lifeEduStudent');

insert into ex_relation (account_name, password, center)
values ('t006', '1111', 'lifeEduInstructor');


drop table if exists administration;

create table administration
(
    id                int primary key auto_increment,
    administration_no varchar(20),
    password          varchar(50),
    name              varchar(20),
    registration_id   varchar(16),
    birth             date,
    gender            varchar(1),
    email             varchar(50),
    phone             varchar(20),
    address           varchar(50),
    id_photo_loc      varchar(5000),
    center            varchar(30),
    created_at        datetime default now()
);

insert into administration (administration_no, password, name, registration_id, birth, email, phone, address,
                            id_photo_loc,
                            center)
values ('a001', '1111', '홍길동', '20000101-3111111', '2000-01-01', 'a001@gmail.com', '010-1111-2222', '어딘가', '증명사진 주소',
        'job');


drop table if exists student;

create table student
(
    id              int primary key auto_increment,
    major           int,
    sub_major       int                  default null,
    student_no      varchar(20),
    password        varchar(50),
    name            varchar(20),
    registration_id varchar(16),
    birth           date,
    gender          varchar(1),
    email           varchar(50),
    phone           varchar(20),
    address         varchar(50),
    id_photo_loc    varchar(500),
    entrance_year   year,
    status          varchar(10),
    grade           int,
    kakao_id        varchar(1000) UNIQUE DEFAULT NULL,
    nickname        varchar(20),
    created_at      date                 default now()
);

insert into student (student_no, password)
values ('s001', '1111');



drop table if exists professor;

create table professor
(
    id              int primary key auto_increment,
    department_id   int,
    professor_no    varchar(20),
    password        varchar(50),
    name            varchar(20),
    registration_id varchar(16),
    birth           date,
    gender          varchar(1),
    email           varchar(50),
    phone           varchar(20),
    address         varchar(50),
    id_photo_loc    varchar(5000),
    entrance_date   date     default now(),
    created_at      datetime default now()
);

insert into professor (professor_no, password)
values ('p001', '1111');


drop table if exists department;

create table department
(
    id         int primary key auto_increment,
    name       varchar(20),
    phone      varchar(20),
    created_at datetime default now()
);

insert into department (name)
values ('컴퓨터공학과');

insert into department (name)
values ('국어국문학과');

insert into department (name)
values ('경영학과');


drop table if exists semester;

create table semester
(
    id         int primary key auto_increment,
    year       int,
    semester   int,
    created_at datetime default now()
);

insert into semester (year, semester)
values (2015, 1);
insert into semester (year, semester)
values (2015, 2);
insert into semester (year, semester)
values (2016, 1);
insert into semester (year, semester)
values (2016, 2);
insert into semester (year, semester)
values (2017, 1);
insert into semester (year, semester)
values (2017, 2);
insert into semester (year, semester)
values (2018, 1);
insert into semester (year, semester)
values (2018, 2);
insert into semester (year, semester)
values (2019, 1);
insert into semester (year, semester)
values (2019, 2);
insert into semester (year, semester)
values (2020, 1);
insert into semester (year, semester)
values (2020, 2);

insert into semester (year, semester)
values (2021, 1);
insert into semester (year, semester)
values (2021, 2);
insert into semester (year, semester)
values (2022, 1);
insert into semester (year, semester)
values (2022, 2);
insert into semester (year, semester)
values (2023, 1);
insert into semester (year, semester)
values (2023, 2);
insert into semester (year, semester)
values (2024, 1);
insert into semester (year, semester)
values (2024, 2);
insert into semester (year, semester)
values (2025, 1);
insert into semester (year, semester)
values (2025, 2);
insert into semester (year, semester)
values (2026, 1);
insert into semester (year, semester)
values (2026, 2);
insert into semester (year, semester)
values (2027, 1);
insert into semester (year, semester)
values (2027, 2);
insert into semester (year, semester)
values (2028, 1);
insert into semester (year, semester)
values (2028, 2);

select *
from semester
where year >= 2022
  and year <= 2025
  and semester <= 1;


drop table if exists student_enroll_semester;

create table student_enroll_semester
(
    id          int primary key auto_increment,
    semester_id int,
    student_id  int,
    credit      int,
    gpa         double,
    created_at  datetime default now()
);

drop table if exists graduated;

create table graduated
(
    id         int primary key auto_increment,
    student_id int,
    date       date,
    created_at datetime default now()
);



