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




