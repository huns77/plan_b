# select *
# from student std
#          inner join hosp_res hrs on std.id = hrs.std_id
#          inner join hosp_res_time hrt on hrt.id = hrs.time_id
#          inner join hosp_doc doc on doc.id = hrt.doc_id
#          inner join hosp_pt hp on hp.res_id = hrs.id
#          inner join hosp_dx hdx on hdx.pt_id = hp.id
#          inner join hosp_dx_dis hdd on hdx.id = hdd.dx_id
#          inner join hosp_disease hd on hd.id = hdd.dis_id
#          inner join hosp_rx hrx on hdx.id = hrx.dx_id
#          inner join hosp_rx_me hrm on hrm.rx_id = hrx.id
#          inner join hosp_medicine hm on hrm.meds_id = hm.id
# where std.id = 3;
#
#
#
# select *
# from student std
#          inner join hosp_reg hrg on std.id = hrg.std_id
#          inner join hosp_doc doc on doc.id = hrg.doc_id
#          inner join hosp_pt hp on hp.res_id = hrg.id
#          inner join hosp_dx hdx on hdx.pt_id = hp.id
#          inner join hosp_dx_dis hdd on hdx.id = hdd.dx_id
#          inner join hosp_disease hd on hd.id = hdd.dis_id
#          inner join hosp_rx hrx on hdx.id = hrx.dx_id
#          inner join hosp_rx_me hrm on hrm.rx_id = hrx.id
#          inner join hosp_medicine hm on hrm.meds_id = hm.id
# where std.id = 3;
#
#
# select *
# from student std
#          inner join hosp_pt pt on std.id = pt.std_id
#          inner join hosp_dx dx on pt.id = dx.pt_id
#          inner join hosp_dx_dis dx_dis on dx.id = dx_dis.dx_id
#          inner join hosp_disease dis on dis.id = dx_dis.dis_id
#          inner join hosp_rx rx on dx.id = rx.dx_id
#          inner join hosp_rx_me rx_me on rx.id = rx_me.rx_id
#          inner join hosp_medicine med on med.id = rx_me.meds_id
# where std.id = 1;
#
#
# select hpt.id              as hpt_id,
#        hpt.std_id          as hpt_std_id,
#        hpt.is_enter        as hpt_is_enter,
#        hpt.is_er           as hpt_is_er,
#        hpt.comment         as hpt_comment,
#        hpt.created_at      as hpt_created_at,
#        std.student_no      as std_student_no,
#        std.name            as std_name,
#        std.registration_id as std_registration_id,
#        std.birth           as std_birth,
#        std.gender          as std_gender,
#        std.email           as std_email,
#        std.phone           as std_phone,
#        std.address         as std_address,
#        std.id_photo_loc    as std_id_photo_loc,
#        std.status          as std_status,
#        std.grade           as std_grade
# from hosp_pt hpt
#          inner join student std on hpt.std_id = std.id
# where hpt.is_enter = false or (hpt.id  not in (select dx.pt_id from hosp_dx dx));
#
# select *
# FROM hosp_pt hpt
#                  INNER JOIN student std ON hpt.std_id = std.id
#                  LEFT JOIN hosp_dx dx ON dx.pt_id = hpt.id
#                  LEFT JOIN hosp_doc doc ON doc.id = hpt.doc_id
#         WHERE hpt.is_enter = false
#            OR hpt.id NOT IN (SELECT dx.pt_id FROM hosp_dx dx)
#         ORDER BY hpt.id ASC;
#
# select *
# from hosp_pt;
#
#
# SELECT d.name FROM isp_recruit ir
#                        INNER JOIN professor p ON p.id = ir.professor_id
#                        INNER JOIN department d ON d.id = p.department_id
#                        INNER JOIN isp_professor_student_score ipss ON ipss.professor_id
# WHERE ir.id = 188;
#
#
# SELECT r.id                AS res_id,
#        r.std_id            AS std_id,
#        r.time_id           AS res_time_id,
#        r.enter             AS res_enter,
#        r.comment           AS res_comment,
#        r.created_at        AS res_created_at,
#
#        std.student_no      AS student_no,
#        std.name            AS student_name,
#        std.registration_id AS registration_id,
#        std.birth           AS birth,
#        std.gender          AS gender,
#        std.email           AS email,
#        std.phone           AS phone,
#        std.address         AS address,
#        std.id_photo_loc    AS id_photo_loc,
#        std.status          AS status,
#        std.grade           AS grade,
#
#        t.id                AS time_id,
#        t.doc_id            AS doc_id,
#        t.date              AS res_date,
#        t.time              AS res_time,
#        t.created_at        AS time_created_at,
#
#        doc.id              AS doc_id,
#        doc.name            AS doc_name,
#        doc.registration_no AS doc_registration_no,
#        doc.gender          AS doc_gender,
#        doc.birth           AS doc_birth,
#        doc.comment         AS doc_comment,
#        doc.specialty       AS doc_specialty,
#        doc.phone           AS doc_phone,
#        doc.room            AS doc_room,
#        doc.created_at      AS doc_created_at
#
# FROM hosp_res r
#          INNER JOIN student std ON r.std_id = std.id
#          LEFT JOIN hosp_res_time t ON r.time_id = t.id
#          LEFT JOIN hosp_doc doc ON t.doc_id = doc.id
# WHERE (t.date = CURDATE() and t.time >= CURTIME()) or t.date > curdate()
#   and std.id = 62
# ORDER BY t.date ASC, t.time ASC;


SELECT hpt.id              AS hpt_id,
       hpt.std_id          AS hpt_std_id,
       hpt.doc_id          AS hpt_doc_id,
       hpt.is_enter        AS hpt_is_enter,
       hpt.is_er           AS hpt_is_er,
       hpt.is_cancel       AS hpt_is_cancel,
       hpt.comment         AS hpt_comment,
       hpt.temp            AS hpt_temp,
       hpt.created_at      AS hpt_created_at,

       std.student_no      AS std_student_no,
       std.name            AS std_name,
       std.registration_id AS std_registration_id,
       std.birth           AS std_birth,
       std.gender          AS std_gender,
       std.email           AS std_email,
       std.phone           AS std_phone,
       std.address         AS std_address,
       std.id_photo_loc    AS std_id_photo_loc,
       std.status          AS std_status,
       std.grade           AS std_grade,

       doc.id              AS doc_id,
       doc.name            AS doc_name,
       doc.registration_no AS doc_registration_no,
       doc.gender          AS doc_gender,
       doc.birth           AS doc_birth,
       doc.comment         AS doc_comment,
       doc.specialty       AS doc_specialty,
       doc.phone           AS doc_phone,
       doc.room            AS doc_room,
       doc.created_at      AS doc_created_at

FROM hosp_pt hpt
         INNER JOIN student std ON hpt.std_id = std.id
         LEFT JOIN hosp_dx dx ON dx.pt_id = hpt.id
         LEFT JOIN hosp_doc doc ON doc.id = hpt.doc_id
WHERE (hpt.is_enter = false
    OR hpt.id NOT IN (SELECT dx.pt_id FROM hosp_dx dx))
  AND DATE(hpt.created_at) = CURDATE()
ORDER BY hpt.id ASC


SELECT r.id                AS res_id,
       r.std_id            AS std_id,
       r.time_id           AS res_time_id,
       r.enter             AS res_enter,
       r.comment           AS res_comment,
       r.created_at        AS res_created_at,

       std.student_no      AS student_no,
       std.name            AS student_name,
       std.registration_id AS registration_id,
       std.birth           AS birth,
       std.gender          AS gender,
       std.email           AS email,
       std.phone           AS phone,
       std.address         AS address,
       std.id_photo_loc    AS id_photo_loc,
       std.status          AS status,
       std.grade           AS grade,

       t.id                AS time_id,
       t.doc_id            AS doc_id,
       t.date              AS res_date,
       t.time              AS res_time,
       t.created_at        AS time_created_at,

       doc.id              AS doc_id,
       doc.name            AS doc_name,
       doc.registration_no AS doc_registration_no,
       doc.gender          AS doc_gender,
       doc.birth           AS doc_birth,
       doc.comment         AS doc_comment,
       doc.specialty       AS doc_specialty,
       doc.phone           AS doc_phone,
       doc.room            AS doc_room,
       doc.created_at      AS doc_created_at

FROM hosp_res r
         INNER JOIN student std ON r.std_id = std.id
         LEFT JOIN hosp_res_time t ON r.time_id = t.id
         LEFT JOIN hosp_doc doc ON t.doc_id = doc.id
WHERE std.id = 81
  AND (
    (t.date = CURDATE() AND t.time >= CURTIME())
        OR t.date > CURDATE()
    )
ORDER BY t.date ASC, t.time ASC;


update student
set kakao_id = null
where id = 62;