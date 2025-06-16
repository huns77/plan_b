drop table if exists hosp_info;

create table hosp_info
(
    id         int primary key auto_increment,
    address    varchar(100),
    zip_code   varchar(10),
    phone      varchar(20),
    fax        varchar(20),
    email      varchar(50),
    created_at datetime default now()
);

# drop table if exists hosp_pt;
#
# create table hosp_pt
# (
#     id         int primary key auto_increment,
#     res_id     int      default 0,
#     reg_id     int      default 0,
#     is_enter   boolean,
#     is_er      boolean,
#     created_at datetime default now()
# );

drop table if exists hosp_pt;

create table hosp_pt
(
    id         int primary key auto_increment,
#     res_id     int      default 0,
#     reg_id     int      default 0,
    std_id     int,
    comment    varchar(200),
    is_enter   boolean,
    is_er      boolean,
    temp       double,
    created_at datetime default now()
);

drop table if exists hosp_dx;

create table hosp_dx
(
    id          int primary key auto_increment,
    pt_id       int,
    symptom     varchar(200),
    history     varchar(200),
    medication  varchar(200),
    temp        varchar(10),
    exam        varchar(200),
    treat_ex    varchar(200),
    judge       varchar(200),
    dx          varchar(200),
    follow_plan varchar(200),
    guide       varchar(200),
    comment     varchar(200),
    created_at  datetime default now()
);

drop table if exists hosp_dx_dis;

create table hosp_dx_dis
(
    id         int primary key auto_increment,
    dx_id      int,
    dis_id     int,
    created_at datetime default now()
);


drop table if exists hosp_rx;

create table hosp_rx
(
    id         int primary key auto_increment,
    dx_id      int,
    comment    varchar(100),
    expiry     int,
    created_at datetime default now()
);

drop table if exists hosp_rx_me;

create table hosp_rx_me
(
    id         int primary key auto_increment,
    rx_id      int,
    med_id     int,
    date_count int,
    frequency  int,
    caution    varchar(100),
    created_at datetime default now()
);


drop table if exists hosp_doc;

create table hosp_doc
(
    id              int primary key auto_increment,
    name            varchar(10),
    registration_no varchar(16),
    gender          varchar(1),
    birth           date,
    comment         varchar(500),
    specialty       varchar(10),
    phone           varchar(13),
    room            varchar(10),
    created_at      datetime default now()
);

drop table if exists hosp_doc_field;

create table hosp_doc_field
(
    id         int primary key auto_increment,
    doc_id     int,
    field      varchar(20),
    created_at datetime default now()
);

drop table if exists hosp_doc_career;

create table hosp_doc_career
(
    id           int primary key auto_increment,
    doc_id       int,
    start_date   date,
    end_date     date,
    company_name varchar(50),
    position     varchar(20),
    created_at   datetime default now()
);

drop table if exists hosp_doc_degree;

create table hosp_doc_degree
(
    id          int primary key auto_increment,
    doc_id      int,
    school_name varchar(50),
    degree      varchar(10),
    major       varchar(20),
    created_at  datetime default now()
);

drop table if exists hosp_res_time;

create table hosp_res_time
(
    id         int primary key auto_increment,
    doc_id     int,
    date       date,
    time       time,
    created_at datetime default now()
);


drop table if exists hosp_res;

create table hosp_res
(
    id         int primary key auto_increment,
    std_id     int,
    time_id    int,
    comment    varchar(200),
    created_at datetime default now()
);

drop table if exists hosp_reg;

create table hosp_reg
(
    id         int primary key auto_increment,
    std_id     int,
    doc_id     int,
    comment    varchar(200),
    created_at datetime default now()
);

drop table if exists hosp_disease;

create table hosp_disease
(
    id         int primary key auto_increment,
    dis3_id    int,
    name       varchar(100),
    created_at datetime default now()
);

drop table if exists hosp_medicine;

create table hosp_medicine
(
    id         int primary key auto_increment,
    med3_id    int,
    name       varchar(100),
    created_at datetime default now()
);

