select *
from student std
         inner join hosp_res hrs on std.id = hrs.std_id
         inner join hosp_res_time hrt on hrt.id = hrs.time_id
         inner join hosp_doc doc on doc.id = hrt.doc_id
         inner join hosp_pt hp on hp.res_id = hrs.id
         inner join hosp_dx hdx on hdx.pt_id = hp.id
         inner join hosp_dx_dis hdd on hdx.id = hdd.dx_id
         inner join hosp_disease hd on hd.id = hdd.dis_id
         inner join hosp_rx hrx on hdx.id = hrx.dx_id
         inner join hosp_rx_me hrm on hrm.rx_id = hrx.id
         inner join hosp_medicine hm on hrm.meds_id = hm.id
where std.id = 3;



select *
from student std
         inner join hosp_reg hrg on std.id = hrg.std_id
         inner join hosp_doc doc on doc.id = hrg.doc_id
         inner join hosp_pt hp on hp.res_id = hrg.id
         inner join hosp_dx hdx on hdx.pt_id = hp.id
         inner join hosp_dx_dis hdd on hdx.id = hdd.dx_id
         inner join hosp_disease hd on hd.id = hdd.dis_id
         inner join hosp_rx hrx on hdx.id = hrx.dx_id
         inner join hosp_rx_me hrm on hrm.rx_id = hrx.id
         inner join hosp_medicine hm on hrm.meds_id = hm.id
where std.id = 3;


select *
from student std
         inner join hosp_pt pt on std.id = pt.std_id
         inner join hosp_dx dx on pt.id = dx.pt_id
         inner join hosp_dx_dis dx_dis on dx.id = dx_dis.dx_id
         inner join hosp_disease dis on dis.id = dx_dis.dis_id
         inner join hosp_rx rx on dx.id = rx.dx_id
         inner join hosp_rx_me rx_me on rx.id = rx_me.rx_id
         inner join hosp_medicine med on med.id = rx_me.meds_id
where std.id = 1;


select hpt.id              as hpt_id,
       hpt.std_id          as hpt_std_id,
       hpt.is_enter        as hpt_is_enter,
       hpt.is_er           as hpt_is_er,
       hpt.comment         as hpt_comment,
       hpt.created_at      as hpt_created_at,
       std.student_no      as std_student_no,
       std.name            as std_name,
       std.registration_id as std_registration_id,
       std.birth           as std_birth,
       std.gender          as std_gender,
       std.email           as std_email,
       std.phone           as std_phone,
       std.address         as std_address,
       std.id_photo_loc    as std_id_photo_loc,
       std.status          as std_status,
       std.grade           as std_grade
from hosp_pt hpt
         inner join student std on hpt.std_id = std.id
where hpt.is_enter = false or (hpt.id  not in (select dx.pt_id from hosp_dx dx));

select *
FROM hosp_pt hpt
                 INNER JOIN student std ON hpt.std_id = std.id
                 LEFT JOIN hosp_dx dx ON dx.pt_id = hpt.id
                 LEFT JOIN hosp_doc doc ON doc.id = hpt.doc_id
        WHERE hpt.is_enter = false
           OR hpt.id NOT IN (SELECT dx.pt_id FROM hosp_dx dx)
        ORDER BY hpt.id ASC;

select *
from hosp_pt;


SELECT d.name FROM isp_recruit ir
                       INNER JOIN professor p ON p.id = ir.professor_id
                       INNER JOIN department d ON d.id = p.department_id
                       INNER JOIN isp_professor_student_score ipss ON ipss.professor_id
WHERE ir.id = 188;