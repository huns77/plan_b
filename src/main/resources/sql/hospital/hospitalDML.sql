insert into hosp_doc (name, registration_no, gender, birth, specialty, phone, room)
values ('이은성', '900101-1111111', 'M', '1990-01-01',  '가정의학과', '010-3242-5452', '진료실1');

insert into hosp_doc (name, registration_no, gender, birth, comment, specialty, phone, room)
values ('의사2', '000101-1111111', 'F', '2000-01-01', '안녕하세요2', '가정의학과', '010-3333-4444', '진료실2');


insert into hosp_res_time (doc_id, date, time)
values (1, '2025-05-14', '10:00');
insert into hosp_res_time (doc_id, date, time)
values (1, '2025-05-14', '11:00');

insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-14', '10:00');
insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-14', '11:00');

insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-17', '10:00');
insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-17', '11:00');

insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-18', '10:00');
insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-18', '11:00');


insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-23', '10:00');
insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-23', '11:00');
insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-24', '10:00');
insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-24', '11:00');
insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-25', '10:00');
insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-25', '11:00');
insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-26', '10:00');
insert into hosp_res_time (doc_id, date, time)
values (1, '2025-06-26', '11:00');

insert into hosp_res_time (doc_id, date, time)
values (3, '2025-06-27', '11:00');
insert into hosp_res_time (doc_id, date, time)
values (3, '2025-06-28', '11:00');
insert into hosp_res_time (doc_id, date, time)
values (3, '2025-06-29', '11:00');
insert into hosp_res_time (doc_id, date, time)
values (3, '2025-06-30', '11:00');


insert into hosp_res (std_id, time_id, comment)
values (62, 114, '아파1');
insert into hosp_res (std_id, time_id, comment)
values (62, 8, '복통');

insert into hosp_res (std_id, time_id, comment)
values (62, 159, '7월1일');


insert into hosp_res (std_id, time_id, comment)
values (2, 5, '아파2');
insert into hosp_res (std_id, time_id, comment)
values (2, 8, '아파6');

insert into hosp_res (std_id, time_id, comment)
values (3, 3, '아파3');
insert into hosp_res (std_id, time_id, comment)
values (3, 7, '아파4');



insert into hosp_res (std_id, time_id, comment)
values (2, 11, '아파24');
insert into hosp_res (std_id, time_id, comment)
values (2, 12, '아파23');
insert into hosp_res (std_id, time_id, comment)
values (2, 13, '아파23');
insert into hosp_res (std_id, time_id, comment)
values (2, 14, '아파23');
insert into hosp_res (std_id, time_id, comment)
values (2, 15, '아파23');
insert into hosp_res (std_id, time_id, comment)
values (2, 16, '아파23');

insert into hosp_reg (std_id, doc_id, comment)
values (3, 1, '아파5');

# insert into hosp_pt (res_id, is_enter, is_er)
# values (1, true, false);
# insert into hosp_pt (res_id, is_enter, is_er)
# values (2, true, false);
# insert into hosp_pt (res_id, is_enter, is_er)
# values (3, false, false);
#
# insert into hosp_pt (res_id, is_enter, is_er)
# values (4, true, false);
#
# insert into hosp_pt (reg_id, is_enter, is_er)
# values (1, true, false);


insert into hosp_pt (std_id, doc_id, is_enter, is_er, temp, comment)
values (1, 1,true, false, 36.5,'아파1');
insert into hosp_pt (std_id, doc_id, is_enter, is_er, temp, comment)
values (2, 1,true, false, 36.6,'아파2');
insert into hosp_pt (std_id, doc_id, is_enter, is_er, temp, comment)
values (3, 1,false, false,36.7, '아파3');

insert into hosp_pt (std_id, doc_id, is_enter, is_er, temp, comment)
values (4, 1,true, false, 36.8,'아파4');

insert into hosp_pt (std_id, doc_id, is_enter, is_er, temp, comment)
values (1, 1,true, false, 36.9,'아파5');

insert into hosp_pt (std_id, doc_id, is_enter, is_er, temp, comment)
values (2, 1,false, false,36.0, '아파6');

insert into hosp_pt (std_id, doc_id, is_enter, is_er, temp, comment)
values (1, 1,false, false,36.1, '아파7');

insert into hosp_pt (std_id, doc_id, is_enter, is_er, temp, comment)
values (4, 1,true, false, 36.2,'아파8');



insert into hosp_dx (pt_id, symptom, history, treat_ex, medication, temp, exam, judge, dx, follow_plan, guide, comment)
values (1, '두통1', '이전에도 가끔씩1', '동네병원1','먹는약 없음1', '36.41', '진찰없음1', '가벼운 두통1', '편두통1', '약 다먹고도 아프면 다시 내원1', '약 드세요1', '기타는 기타1');

insert into hosp_dx (pt_id, symptom, history,treat_ex, medication, temp, exam, judge, dx, follow_plan, guide, comment)
values (2, '배아파1', '과민성 대장 증후군1', '대학병원1','일반 지사제1', '37.41', '청진기 진찰1', '과민성 대장 증후군으로 인한 장염1', '장염1', '약 다먹고도 아프면 다시 내원1', '약 드세요1', '기타는 기타3');

insert into hosp_dx (pt_id, symptom, history, treat_ex, medication, temp, exam, judge, dx, follow_plan, guide, comment)
values (4, '배아파2', '과민성 대장 증후군2', '중급병원', '일반 지사제2', '37.42', '청진기 진찰2', '과민성 대장 증후군으로 인한 장염2', '장염2', '약 다먹고도 아프면 다시 내원2', '약 드세요2', '기타는 기타4');

insert into hosp_dx (pt_id, symptom, history, treat_ex, medication, temp, exam, judge, dx, follow_plan, guide, comment)
values (5, '배아파3', '과민성 대장 증후군3', '보건소','일반 지사제3', '37.43', '청진기 진찰3', '과민성 대장 증후군으로 인한 장염3', '장염3', '약 다먹고도 아프면 다시 내원3', '약 드세요3', '기타는 기타5');

insert into hosp_dx_img (dx_id, path, name)
values (1, '1path', '1name');
insert into hosp_dx_img (dx_id, path, name)
values (1, '1-1path', '1-1name');

insert into hosp_dx_img (dx_id, path, name)
values (2, '2path', '2name');
insert into hosp_dx_img (dx_id, path, name)
values (2, '2-1path', '2-1name');
insert into hosp_dx_img (dx_id, path, name)
values (3, '3path', '3name');

insert into hosp_dx_img (dx_id, path, name)
values (4, '4path', '4name');
insert into hosp_dx_img (dx_id, path, name)
values (4, '4-1path', '4-2path');

insert into hosp_receipt (dx_id, amount)
values (1, 20000);
insert into hosp_receipt (dx_id, amount)
values (2, 20000);
insert into hosp_receipt (dx_id, amount)
values (3, 20000);
insert into hosp_receipt (dx_id, amount)
values (4, 20000);

insert into hosp_payment (receipt_id, method)
values (1, '카드');


insert into hosp_rx (dx_id, comment, expiry)
values (1, '1번 처방전', 3);

insert into hosp_rx (dx_id, comment, expiry)
values (2, '2번 처방전', 3);

insert into hosp_rx (dx_id, comment, expiry)
values (3, '3번 처방전', 3);

insert into hosp_rx (dx_id, comment, expiry)
values (4, '4번 처방전', 3);

insert into hosp_dx_dis (dx_id, dis_id)
values (1, 1);
insert into hosp_dx_dis (dx_id, dis_id)
values (1, 2);
insert into hosp_dx_dis (dx_id, dis_id)
values (2, 2);
insert into hosp_dx_dis (dx_id, dis_id)
values (3, 3);
insert into hosp_dx_dis (dx_id, dis_id)
values (4, 6);
insert into hosp_dx_dis (dx_id, dis_id)
values (4, 7);

insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, caution)
values (1, 1, 3, 3, 1, '주의1');
insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, caution)
values (1, 3, 3, 3, 1, '주의2');


insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, caution)
values (2, 2, 5, 2, 1,'주의3');
insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, caution)
values (2, 4, 5, 1, 3,'주의4');
insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, caution)
values (2, 5, 5, 3, 1,'주의5');

insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, caution)
values (3, 1, 3, 3, 1,'주의6');
insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, caution)
values (3, 6, 3, 1, 2,'주의7');
insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, caution)
values (3, 7, 3, 1, 1,'주의8');

insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, caution)
values (4, 2, 3, 3, 1,'주의9');
insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, caution)
values (4, 5, 3, 3, 1,'주의10');



insert into hosp_disease (dis3_id, name)
values (1, '감기');
insert into hosp_disease (dis3_id, name)
values (2, '인후염');
insert into hosp_disease (dis3_id, name)
values (1, '편도선염');
insert into hosp_disease (dis3_id, name)
values (2, '급성 위염');
insert into hosp_disease (dis3_id, name)
values (3, '장염');
insert into hosp_disease (dis3_id, name)
values (4, '요통');
insert into hosp_disease (dis3_id, name)
values (5, '알레르기 비염');
insert into hosp_disease (dis3_id, name)
values (5, '고혈압');
insert into hosp_disease (dis3_id, name)
values (5, '당뇨병');
insert into hosp_disease (dis3_id, name)
values (5, '역류성 식도염');
insert into hosp_disease (dis3_id, name)
values (5, '피부염');

insert into hosp_medicine (med3_id, name)
values (1, '타이레놀');
insert into hosp_medicine (med3_id, name)
values (1, '부루펜');
insert into hosp_medicine (med3_id, name)
values (3, '지르텍');
insert into hosp_medicine (med3_id, name)
values (2, '클라리틴');
insert into hosp_medicine (med3_id, name)
values (4, '넥시움');
insert into hosp_medicine (med3_id, name)
values (2, '개비스콘');
insert into hosp_medicine (med3_id, name)
values (1, '가스터');
insert into hosp_medicine (med3_id, name)
values (1, '로프민');
insert into hosp_medicine (med3_id, name)
values (1, '비오플');
insert into hosp_medicine (med3_id, name)
values (1, '포스파루겔');
insert into hosp_medicine (med3_id, name)
values (1, '부스코판');
insert into hosp_medicine (med3_id, name)
values (1, '미오날');
insert into hosp_medicine (med3_id, name)
values (1, '디오반');
insert into hosp_medicine (med3_id, name)
values (1, '노바스크');
insert into hosp_medicine (med3_id, name)
values (1, '코자');
insert into hosp_medicine (med3_id, name)
values (1, '글루코파지');
insert into hosp_medicine (med3_id, name)
values (1, '아마릴');
insert into hosp_medicine (med3_id, name)
values (1, '리도멕스');
insert into hosp_medicine (med3_id, name)
values (1, '더모베이트');


insert into hosp_pt (std_id, doc_id, comment, temp, created_at)
values (62, 3, '비염', 36.0, '2025-05-26');

insert into hosp_dx (pt_id, symptom, history, medication, dx, guide, created_at)
values (1, '비염', '알레르기 비염', '비염약', '비염', '비염약 처방', '2025-05-26');

insert into hosp_dx_dis (dx_id, dis_id, created_at)
values (1, 7, '2025-05-26');

insert into hosp_rx (dx_id, expiry, created_at)
values (1, 3, '2025-05-26');

insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, created_at)
values (1, 3, 3, 2, 1, '2025-05-26');

insert into hosp_receipt (dx_id, amount, created_at)
values (1, 20000, '2025-05-26');

insert into hosp_payment (receipt_id, method, created_at)
values (1, 'KAKAO', '2025-05-26');



insert into hosp_pt (std_id, doc_id, comment, temp, created_at)
values (62, 3, '복통', 36.0, '2025-05-30 14:00');

insert into hosp_dx (pt_id, symptom, history, exam, judge, dx, guide, created_at)
values (2, '복통', '과민성 대장 증후군', '청진', '복부 가스','장염', '지사제, 정장제 처방', '2025-05-30  14:00');

insert into hosp_dx_dis (dx_id, dis_id, created_at)
values (2, 5, '2025-05-30  14:00');

insert into hosp_rx (dx_id, expiry, created_at)
values (2, 3, '2025-05-30  14:00');

insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, created_at)
values (2, 8, 3, 2, 1, '2025-05-30  14:00');
insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, created_at)
values (2, 9, 3, 2, 1, '2025-05-30  14:00');
insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, created_at)
values (2, 10, 3, 2, 1, '2025-05-30  14:00');

insert into hosp_receipt (dx_id, amount, created_at)
values (2, 20000, '2025-05-30  14:00');

insert into hosp_payment (receipt_id, method, created_at)
values (2, 'KAKAO', '2025-05-30  14:00');



insert into hosp_pt (std_id, doc_id, comment, temp, created_at)
values (62, 3, '감기', 36.0, '2025-06-11 10:00');

insert into hosp_dx (pt_id, symptom, exam, temp, medication,judge, dx, guide, created_at)
values (3, '감기', '후두경 검사', '38.4','일반 감기약','감기 몸살','감기', '해열진통제 처방', '2025-06-11 10:00');

insert into hosp_dx_dis (dx_id, dis_id, created_at)
values (3, 1, '2025-06-11 10:00');

insert into hosp_rx (dx_id, expiry, created_at)
values (3, 3, '2025-06-11 10:00');

insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, created_at)
values (3, 1, 3, 2, 1, '2025-06-11 10:00');
insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, created_at)
values (3, 2, 3, 2, 1, '2025-06-11 10:00');

insert into hosp_receipt (dx_id, amount, created_at)
values (3, 20000, '2025-06-11 10:00');

insert into hosp_payment (receipt_id, method, created_at)
values (3, 'KAKAO', '2025-06-11 10:00');



insert into hosp_pt (std_id, doc_id, comment, temp, created_at)
values (62, 3, '역류성 식도염', 36.0, '2025-06-20 11:00');

insert into hosp_dx (pt_id, symptom, exam, judge, dx, guide, created_at)
values (4, '역류성 식도염', '후두경 검사', '식도염','역류성 식도염', '위산 분비 억제제 처방', '2025-06-20 11:00');

insert into hosp_dx_dis (dx_id, dis_id, created_at)
values (4, 10, '2025-06-20 11:00');

insert into hosp_rx (dx_id, expiry, created_at)
values (4, 3, '2025-06-20 11:00');

insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, created_at)
values (4, 5, 3, 2, 1, '2025-06-20 11:00');
insert into hosp_rx_me (rx_id, med_id, duration, frequency, count, created_at)
values (4, 7, 3, 2, 1, '2025-06-20 11:00');

insert into hosp_receipt (dx_id, amount, created_at)
values (4, 20000, '2025-06-20 11:00');

insert into hosp_payment (receipt_id, method, created_at)
values (4, 'KAKAO', '2025-06-20 11:00')