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
values ('E202503001', '1111', 'internship');
insert into ex_relation (account_name, password, center)
values ('E202503002', '1111', 'internship');
insert into ex_relation (account_name, password, center)
values ('E202403001', '1111', 'internship');
insert into ex_relation (account_name, password, center)
values ('E202403002', '1111', 'internship');
insert into ex_relation (account_name, password, center)
values ('E202303001', '1111', 'internship');

insert into ex_relation (account_name, password, center)
values ('t006', '1111', 'lifeEduInstructor');

insert into ex_relation (account_name, password, center)
values ('t007', '1111', 'hospital');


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
values ('국어국문학과');
insert into department (name)
values ('영어영문학과');
insert into department (name)
values ('중어중문학과');
insert into department (name)
values ('일어일문학과');
insert into department (name)
values ('독어독문학과');
insert into department (name)
values ('프랑스어문학과');
insert into department (name)
values ('철학과');
insert into department (name)
values ('사학과');


insert into department (name)
values ('경영학과');
insert into department (name)
values ('경제학과');
insert into department (name)
values ('정치외교학과');
insert into department (name)
values ('행정학과');
insert into department (name)
values ('사회학과');
insert into department (name)
values ('심리학과');
insert into department (name)
values ('언론홍보학과');
insert into department (name)
values ('관광학과');


insert into department (name)
values ('수학과');
insert into department (name)
values ('물리학과');
insert into department (name)
values ('화학과');
insert into department (name)
values ('생명공학과');
insert into department (name)
values ('통계학과');

insert into department (name)
values ('기계공학과');
insert into department (name)
values ('전기전자공학과');
insert into department (name)
values ('컴퓨터공학');
insert into department (name)
values ('산업공학과');
insert into department (name)
values ('화학공학과');
insert into department (name)
values ('건축공학과');
insert into department (name)
values ('토목공학과');
insert into department (name)
values ('신소재공학과');
insert into department (name)
values ('에너지공학과');

insert into department (name)
values ('의예과');
insert into department (name)
values ('치의예과');
insert into department (name)
values ('한의예과');
insert into department (name)
values ('약학과');
insert into department (name)
values ('간호학과');

insert into department (name)
values ('실용음악과');

insert into department (name)
values ('스포츠과학과');


drop table if exists semester;

create table semester
(
    id         int primary key auto_increment,
    year       int,
    semester   int,
    start_date date,
    end_date   date,
    created_at datetime default now()
);

insert into semester (year, semester, start_date, end_date)
values (2015, 1, '2015-03-01', '2015-06-23');
insert into semester (year, semester, start_date, end_date)
values (2015, 2, '2015-09-01', '2015-12-23');
insert into semester (year, semester, start_date, end_date)
values (2016, 1, '2016-03-01', '2016-06-23');
insert into semester (year, semester, start_date, end_date)
values (2016, 2, '2016-09-01', '2016-12-23');
insert into semester (year, semester, start_date, end_date)
values (2017, 1, '2017-03-01', '2017-06-23');
insert into semester (year, semester, start_date, end_date)
values (2017, 2, '2017-09-01', '2017-12-23');
insert into semester (year, semester, start_date, end_date)
values (2018, 1, '2018-03-01', '2018-06-23');
insert into semester (year, semester, start_date, end_date)
values (2018, 2, '2018-09-01', '2018-12-23');
insert into semester (year, semester, start_date, end_date)
values (2019, 1, '2019-03-01', '2019-06-23');
insert into semester (year, semester, start_date, end_date)
values (2019, 2, '2019-09-01', '2019-12-23');
insert into semester (year, semester, start_date, end_date)
values (2020, 1, '2020-03-01', '2020-06-23');
insert into semester (year, semester, start_date, end_date)
values (2020, 2, '2020-09-01', '2020-12-23');

insert into semester (year, semester, start_date, end_date)
values (2021, 1, '2021-03-01', '2021-06-23');
insert into semester (year, semester, start_date, end_date)
values (2021, 2, '2021-09-01', '2021-12-23');
insert into semester (year, semester, start_date, end_date)
values (2022, 1, '2022-03-01', '2022-06-23');
insert into semester (year, semester, start_date, end_date)
values (2022, 2, '2022-09-01', '2022-12-23');
insert into semester (year, semester, start_date, end_date)
values (2023, 1, '2023-03-01', '2023-06-23');
insert into semester (year, semester, start_date, end_date)
values (2023, 2, '2023-09-01', '2023-12-23');
insert into semester (year, semester, start_date, end_date)
values (2024, 1, '2024-03-01', '2024-06-23');
insert into semester (year, semester, start_date, end_date)
values (2024, 2, '2024-09-01', '2024-12-23');
insert into semester (year, semester, start_date, end_date)
values (2025, 1, '2025-03-01', '2025-06-23');
insert into semester (year, semester, start_date, end_date)
values (2025, 2, '2025-09-01', '2025-12-23');
insert into semester (year, semester, start_date, end_date)
values (2026, 1, '2026-03-01', '2026-06-23');
insert into semester (year, semester, start_date, end_date)
values (2026, 2, '2026-09-01', '2026-12-23');
insert into semester (year, semester, start_date, end_date)
values (2027, 1, '2027-03-01', '2027-06-23');
insert into semester (year, semester, start_date, end_date)
values (2027, 2, '2027-09-01', '2027-12-23');
insert into semester (year, semester, start_date, end_date)
values (2028, 1, '2028-03-01', '2028-06-23');
insert into semester (year, semester, start_date, end_date)
values (2028, 2, '2028-09-01', '2028-12-23');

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



