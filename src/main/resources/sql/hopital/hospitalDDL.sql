drop table if exists hosp_patient;

create table hosp_patient
(
    id         int primary key auto_increment,
    std_id     int,
    is_enter   boolean,
    is_er      boolean,
    comment    varchar(100),
    created_at datetime default now()
);

# drop table if exists hosp_treat;
#
# create table hosp_treat(
#     id
# );