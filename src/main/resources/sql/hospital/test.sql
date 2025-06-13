select
    hpt.id as hpt_id, hpt.std_id as hpt_std_id, hpt.is_enter as hpt_is_enter, hpt.is_er as hpt_is_er, hpt.comment as hpt_comment, hpt.created_at as hpt_created_at,
    std.student_no as std_student_no, std.name as std_name, std.registration_id as std_registration_id, std.birth as std_birth, std.gender as std_gender, std.email as std_email, std.phone as std_phone, std.address as std_address, std.id_photo_loc as std_id_photo_loc, std.status as std_status, std.grade as std_grade
from hosp_pt hpt
         inner join student std on hpt.std_id = std.id
where hpt.is_enter = false;