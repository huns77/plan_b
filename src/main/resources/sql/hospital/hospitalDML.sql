insert into hosp_pt (std_id, doc_id, is_enter, is_er, comment)
values (2,1, true, false, '아파1');

insert into hosp_pt (std_id, doc_id, is_enter, is_er, comment)
values (5,2, true, false, '아파5');

insert into hosp_pt (std_id, doc_id, is_enter, is_er, comment)
values (2, 1,false, false, '아파2');

insert into hosp_pt (std_id, doc_id, is_enter, is_er, comment)
values (3, 2,false, false, '아파3');

insert into hosp_pt (std_id, doc_id, is_enter, is_er, comment)
values (4, 2,false, false, '아파4');

insert into hosp_pt (std_id, doc_id, is_enter, is_er, comment)
values (5, 1,false, false, '아파6');


insert into hosp_dx (pt_id, symptom, history, medication, temp, exam, judge, dx, follow_plan, guide, comment)
values (1, '두통', '이전에도 가끔씩', '먹는약 없음', '36.4', '진찰없음', '가벼운 두통', '편두통', '약 다먹고도 아프면 다시 내원', '약 드세요', '기타는 기타');


insert into hosp_dx (pt_id, symptom, history, medication, temp, exam, judge, dx, follow_plan, guide, comment)
values (2, '배아파', '과민성 대장 증후군', '일반 지사제', '37.4', '청진기 진찰', '과민성 대장 증후군으로 인한 장염', '장염', '약 다먹고도 아프면 다시 내원', '약 드세요', '기타는 기타');

