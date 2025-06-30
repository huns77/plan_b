window.addEventListener("DOMContentLoaded", () => {
    renderWaitingList();
    // setInterval(renderWaitingList, 3000);

    showWaitingListBtnAction();
    showReservationListBtnAction();
    showVisitedListBtnAction();

    tempImg();

    searchDiagnosis();
    searchMedicine();

    updateCurrentDateTime();
});

const searchDiagnosis = function () {
    attachAutocomplete(
        'diagnosisInput',
        '/api/hosp/exrelation/disease?query=',
        selectedItem => {
            console.log('선택된 진단:', selectedItem.id, selectedItem.name);
            // 여기서 선택된 객체를 이용해 추가 로직 실행
            renderDiagnosis(selectedItem.id, selectedItem.name);
        }
    );
};

const searchMedicine = function () {
    attachAutocomplete(
        'medicineInput',
        '/api/hosp/exrelation/medicine?query=',
        selectedItem => {
            console.log('선택된 처방약:', selectedItem.id, selectedItem.name);
            // 여기서 선택된 객체를 이용해 추가 로직 실행
            renderMedicine(selectedItem.id, selectedItem.name);
        }
    );
};

// const renderDiagnosis = function (id, name) {
//     const diagnosisList = document.getElementById('diagnosisList');
//
//     const rowEachDiagnosis = document.querySelector('#template .rowEachDiagnosis').cloneNode(true);
//     rowEachDiagnosis.dataset.id = id;
//
//     const inputDiagnosis = rowEachDiagnosis.querySelector('.inputDiagnosis');
//     inputDiagnosis.value = name;
//
//     diagnosisList.appendChild(rowEachDiagnosis);
// };
//
// const renderMedicine = function (id, name) {
//     const medicineList = document.getElementById('medicineList');
//
//     const rowEachMedicine = document.querySelector('#template .rowEachMedicine').cloneNode(true);
//     rowEachMedicine.dataset.id = id;
//
//     const inputMedicine = rowEachMedicine.querySelector('.inputMedicine');
//     inputMedicine.innerText = name;
//
//     medicineList.appendChild(rowEachMedicine);
// };

const renderDiagnosis = function (id, name) {
    const diagnosisList = document.getElementById('diagnosisList');
    const row = document.querySelector('#template .rowEachDiagnosis').cloneNode(true);

    // id 저장
    row.dataset.id = id;
    // 값 채우기
    row.querySelector('.inputDiagnosis').value = name;
    // 삭제 버튼 클릭 시 row 제거
    row.querySelector('.btn-delete')
        .addEventListener('click', () => row.remove());

    diagnosisList.appendChild(row);
};

const renderMedicine = function (id, name) {
    const medicineList = document.getElementById('medicineList');
    const row = document.querySelector('#template .rowEachMedicine').cloneNode(true);

    // id 저장
    row.dataset.id = id;
    // 이름 출력
    row.querySelector('.inputMedicine').value = name;
    // 삭제 버튼 클릭 시 row 제거
    row.querySelector('.btn-delete')
        .addEventListener('click', () => row.remove());

    medicineList.appendChild(row);
};

const renderModalPersonalChart = function (patient) {
    fetch(`/api/hosp/exrelation/personalChart?stdId=${patient['stdId']}`)
        .then(response => response.json())
        .then(list => {

            const modalTitleChartName = document.getElementById('modalTitleChartName');
            modalTitleChartName.innerText = patient['name'];

            const modalChartGender = document.getElementById('modalChartGender');
            modalChartGender.innerText = patient['gender'] === 'F' ? '여성' : '남성';

            const modalChartStdNo = document.getElementById('modalChartStdNo');
            modalChartStdNo.innerText = patient['studentNo'];

            const modalChartTemp = document.getElementById('modalChartTemp');
            modalChartTemp.innerText = patient['temp'];

            const modalChartComment = document.getElementById('modalChartComment');
            modalChartComment.innerText = patient['comment'];

            const modalChartIsEr = document.getElementById('modalChartIsEr');
            modalChartIsEr.innerText = patient['er'] === true ? '응급' : '';

            const colModalVisitHistoryListBox = document.getElementById('colModalVisitHistoryListBox');
            colModalVisitHistoryListBox.innerHTML = '';
            renderVisitHistory(list, colModalVisitHistoryListBox);

            popupModalPersonalChart();
        });
};

const popupModalPersonalChart = function () {
    const modalEl = document.getElementById('modalPersonalChart');
    const modalPersonalChart = bootstrap.Modal.getOrCreateInstance(modalEl, {});
    modalPersonalChart.show();
};

const renderWaitingList = function () {
    fetch(`/api/hosp/exrelation/waitingAndTreatPTList`)
        .then(response => response.json())
        .then(list => {
            // console.log(list);

            list.sort((a, b) => (b.enter === true) - (a.enter === true));

            const colWaitingListBox = document.getElementById('colWaitingListBox');
            colWaitingListBox.innerHTML = '';

            if (list.length > 0) {
                const listCount = list.length;
                let count = 1;

                const waitingCount = document.getElementById('colWaitingCount');
                waitingCount.innerText = list.length;

                for (let patient of list) {
                    const rowEachWaiting = document.querySelector('#template .rowEachWaiting').cloneNode(true);
                    const stdId = rowEachWaiting.querySelector('.colStdId');
                    stdId.innerText = patient['studentNo'];

                    const name = rowEachWaiting.querySelector('.colName');
                    name.innerText = patient['name'];
                    name.onclick = () => {
                        renderModalPersonalChart(patient);
                    };

                    const gender = rowEachWaiting.querySelector('.colGender');
                    gender.innerText = patient['gender'] === 'M' ? '남' : '여';

                    const age = rowEachWaiting.querySelector('.colAge');
                    age.innerText = calculateAge(patient['birth']) + '세';

                    const comment = rowEachWaiting.querySelector('.colPTComment');
                    comment.innerText = patient['comment'];

                    const isEnter = rowEachWaiting.querySelector('.btnIsEnter');
                    if (patient['enter'] === true) {
                        isEnter.innerText = '진료중';
                        renderChart(patient);
                        treatFinAction(patient['id'])
                        roomEmpty = false;
                    } else {
                        isEnter.innerText = '대기';
                        if (roomEmpty === undefined) {
                            roomEmpty = true;
                        }
                    }

                    const er = rowEachWaiting.querySelector('.colEr');
                    if (patient['er'] === true) {
                        er.innerText = '긴급';
                    }

                    const waitingBtn = rowEachWaiting.querySelector('.waitingBtn');
                    waitingBtn.onclick = () => {
                        roomEmpty = true;
                        waitingBtnAction(patient['id'])
                    }

                    const treatBtn = rowEachWaiting.querySelector('.treatBtn');
                    treatBtn.onclick = () => {
                        if (roomEmpty === true) {
                            roomEmpty = false;
                            treatBtnAction(patient['id'], patient['stdId']);
                        } else {
                            alert("진료 중인 환자가 있습니다");
                            // console.log("진료실에 사람이 있습니다");
                        }
                    };

                    // if (patient['enter'] === true) {
                        // 진료 중이면 맨 위로
                        // colWaitingListBox.prepend(rowEachWaiting);
                    // } else {
                        // 대기 중이면 아래로
                        colWaitingListBox.appendChild(rowEachWaiting);
                    // }

                    if (count < listCount) {
                        // console.log(count + '-' + listCount);
                        const rowBorderBottomLine = document.querySelector('#template .rowBorderBottomLine').cloneNode(true);
                        colWaitingListBox.appendChild(rowBorderBottomLine);
                        count++;
                    }
                }

            } else {
                const rowEmptyWaiting = document.querySelector('#template .rowEmptyWaiting').cloneNode(true);
                colWaitingListBox.appendChild(rowEmptyWaiting);
            }
        });
};

// 1) "보내기" 버튼에 클릭 핸들러 등록
const treatFinAction = function (ptId) {
    const btns = document.getElementsByClassName('colTreatFin');
    Array.from(btns).forEach(btn =>
        btn.addEventListener('click', () => submitChart(ptId))
    );
};

// 2) 폼 데이터를 수집해서 서버로 전송
// 2) 폼 데이터를 수집해서 서버로 전송
function submitChart(ptId) {
    // 0) 등록 전 확인
    if (!confirm("차트를 등록하시겠습니까?")) {
        return;
    }

    // helper: 빈 문자열이면 null 반환
    const orNull = v => {
        if (typeof v === 'string') {
            const t = v.trim();
            return t === '' ? null : t;
        }
        return v == null ? null : v;
    };

    // 1) 단일 입력 필드 수집 (빈 문자열→null)
    const symptom     = orNull(document.getElementById('symptom').value);
    const treatEx     = orNull(document.getElementById('treatEx').value);
    const history     = orNull(document.getElementById('history').value);
    const medication  = orNull(document.getElementById('medicine').value);
    const exam        = orNull(document.getElementById('exam').value);
    const judge       = orNull(document.getElementById('judge').value);
    const dx          = orNull(document.getElementById('dx').value);
    const followPlan  = orNull(document.getElementById('followPlan').value);
    const guide       = orNull(document.getElementById('guide').value);
    const comment     = orNull(document.getElementById('comment').value);

    // 2) 사진 파일 수집 (최대 3장)
    const photosInput = document.getElementById('medicalPhotosInput');
    const files       = Array.from(photosInput.files).slice(0, 3);

    // 3) 진단명 리스트 수집
    const diagnoses = Array.from(
        document.querySelectorAll('#diagnosisList .rowEachDiagnosis')
    ).map(row => ({
        id:   orNull(row.dataset.id),
        name: orNull(row.querySelector('.inputDiagnosis').value)
    }));
    const diagnosesPayload = diagnoses.length > 0
        ? JSON.stringify(diagnoses)
        : null;

    // 4) 처방약 리스트 수집
    const prescriptions = Array.from(
        document.querySelectorAll('#medicineList .rowEachMedicine')
    ).map(row => ({
        id:        orNull(row.dataset.id),
        name:      orNull(row.querySelector('.inputMedicine').value),
        count:     orNull(row.querySelector('.count').value),
        frequency: orNull(row.querySelector('.frequency').value),
        duration:  orNull(row.querySelector('.duration').value)
    }));
    const prescriptionsPayload = prescriptions.length > 0
        ? JSON.stringify(prescriptions)
        : null;

    // ─────────────────────────────────────────────
    // 여기서 “아무 입력도 없으면” 경고 후 중단
    if (
        symptom   === null &&
        treatEx   === null &&
        history   === null &&
        medication=== null &&
        exam      === null &&
        judge     === null &&
        dx        === null &&
        followPlan=== null &&
        guide     === null &&
        comment   === null &&
        diagnosesPayload     === null &&
        prescriptionsPayload === null &&
        files.length === 0
    ) {
        alert("한 개 이상의 항목을 입력하셔야 등록할 수 있습니다.");
        return;
    }
    // ─────────────────────────────────────────────

    // 5) FormData 에 담기 (null 값은 append 하지 않음)
    const form = new FormData();
    form.append('ptId', ptId);

    if (symptom    !== null) form.append('symptom',     symptom);
    if (treatEx    !== null) form.append('treatEx',     treatEx);
    if (history    !== null) form.append('history',     history);
    if (medication !== null) form.append('medicine',    medication);
    if (exam       !== null) form.append('exam',        exam);
    if (judge      !== null) form.append('judge',       judge);
    if (dx         !== null) form.append('dx',          dx);
    if (followPlan !== null) form.append('followPlan',  followPlan);
    if (guide      !== null) form.append('guide',       guide);
    if (comment    !== null) form.append('comment',     comment);

    if (diagnosesPayload     !== null) form.append('diagnoses',     diagnosesPayload);
    if (prescriptionsPayload !== null) form.append('prescriptions', prescriptionsPayload);

    files.forEach(file => form.append('photos', file));

    // 6) 서버로 전송
    fetch('/api/hosp/exrelation/submitChart', {
        method: 'POST',
        body:   form
    })
        .then(res => {
            if (!res.ok) throw new Error(`HTTP ${res.status}`);
            return res.json();
        })
        .then(json => {
            alert('전송 성공');
            location.reload();
        })
        .catch(err => {
            console.error(err);
            alert('전송 실패');
        });
}

const tempImg = function () {

    const input = document.getElementById('medicalPhotosInput');
    const previewContainer = document.getElementById('medicalPhotosPreview');

    input.addEventListener('change', () => {
        // 기존 프리뷰 초기화
        previewContainer.innerHTML = '';

        const allFiles = Array.from(input.files);
        if (allFiles.length > 3) {
            alert('이미지는 최대 3장까지만 선택할 수 있습니다.');
        }

        // 최대 3개까지만 처리
        const filesToShow = allFiles.slice(0, 3);

        filesToShow.forEach(file => {
            if (!file.type.startsWith('image/')) return;

            const reader = new FileReader();
            reader.onload = e => {
                const img = document.createElement('img');
                img.src = e.target.result;
                img.className = 'img-fluid rounded';
                img.style.maxHeight = '6rem';
                img.style.objectFit = 'cover';
                img.style.display = 'inline-block';
                img.style.marginRight = '0.5rem';
                previewContainer.appendChild(img);
            };
            reader.readAsDataURL(file);
        });
    });

};

const waitingBtnAction = function (ptId) {
    // console.log("waiting");
    // console.log(ptId);

    fetch(`/api/hosp/exrelation/waitingPt?ptId=${ptId}`)
        .then(response => response.json())
        .then(json => {
            // console.log(json);
        });
    renderWaitingList();
};

let roomEmpty;

const treatBtnAction = function (ptId, stdId) {
    // console.log("treat");
    // console.log(ptId);

    fetch(`/api/hosp/exrelation/enteringPt?ptId=${ptId}`)
        .then(response => response.json())
        .then(json => {
            // console.log(json);
        });
    renderWaitingList();
    // renderChart(stdId);
};

function renderVisitHistory(list, DOM) {
    if (list.length > 0) {
        const listCount = list.length;
        let count = 1;

        for (let history of list) {
            if (history['hospDxDetailDto']['id'] === 0) {
                const rowChartVisitHistoryToday = document.querySelector("#template .rowChartVisitHistoryToday").cloneNode(true);

                const spanChartVisitHistoryTodayDate = rowChartVisitHistoryToday.querySelector('.spanChartVisitHistoryTodayDate');
                let today = new Date();

                let year = today.getFullYear(); // 년도

                let month = today.getMonth() + 1;  // 월
                month = month < 10 ? '0' + month : month;

                let date = today.getDate();  // 날짜
                date = date < 10 ? '0' + date : date;

                let day = today.getDay();  // 요일
                const daysOfWeek = ['일', '월', '화', '수', '목', '금', '토'];
                let dayName = daysOfWeek[day];

                spanChartVisitHistoryTodayDate.innerText = year + '-' + month + '-' + date;

                const spanChartVisitHistoryTodayDay = rowChartVisitHistoryToday.querySelector('.spanChartVisitHistoryTodayDay');
                spanChartVisitHistoryTodayDay.innerText = "(" + dayName + " - 오늘)";

                const spanChartVisitHistoryTodayDoc = rowChartVisitHistoryToday.querySelector('.spanChartVisitHistoryTodayDoc');
                spanChartVisitHistoryTodayDoc.innerText = history['hospDocDto']['name'];

                DOM.appendChild(rowChartVisitHistoryToday);

                // const rowBorderBottomLine = document.querySelector('#template .rowBorderBottomLine').cloneNode(true);
                // DOM.appendChild(rowBorderBottomLine);
            } else {
                const rowEachChartVisitHistory = document.querySelector('#template .rowEachChartVisitHistory').cloneNode(true);

                const dateString = history['hospDxDetailDto']['createdAt'].substring(0, 10);

                const spanChartVisitHistoryDate = rowEachChartVisitHistory.querySelector('.spanChartVisitHistoryDate');
                spanChartVisitHistoryDate.innerText = dateString;

                const spanChartVisitHistoryDay = rowEachChartVisitHistory.querySelector('.spanChartVisitHistoryDay');
                spanChartVisitHistoryDay.innerText = formatRelativeDate(dateString);

                // const colChartHistoryChevron = rowEachChartVisitHistory.querySelector('.colChartHistoryChevron');
                // const chartHistoryChevron = rowEachChartVisitHistory.querySelector('.chartHistoryChevron');
                // const rowChartVisitHistoryDetail = rowEachChartVisitHistory.querySelector('.rowChartVisitHistoryDetail');
                // colChartHistoryChevron.onclick = () => {
                //     if (rowChartVisitHistoryDetail.className.includes('d-none')) {
                //         rowChartVisitHistoryDetail.classList.remove('d-none');
                //
                //         chartHistoryChevron.classList.remove('bi-chevron-down');
                //         chartHistoryChevron.classList.add('bi-chevron-up');
                //     } else {
                //         rowChartVisitHistoryDetail.classList.add('d-none');
                //
                //         chartHistoryChevron.classList.remove('bi-chevron-up');
                //         chartHistoryChevron.classList.add('bi-chevron-down');
                //     }
                // };

                const colChartHistoryChevron = rowEachChartVisitHistory.querySelector('.colChartHistoryChevron');
                const chartHistoryChevron = rowEachChartVisitHistory.querySelector('.chartHistoryChevron');
                const rowChartVisitHistoryDetail = rowEachChartVisitHistory.querySelector('.rowChartVisitHistoryDetail');
                colChartHistoryChevron.onclick = () => {
                    if (rowChartVisitHistoryDetail.className.includes('d-none')) {
                        // 열기
                        rowChartVisitHistoryDetail.classList.remove('d-none');
                        spanChartVisitHistoryDate.classList.add('chart-visit-selected');
                        spanChartVisitHistoryDay.classList.add('chart-visit-selected');
                        chartHistoryChevron.classList.remove('bi-chevron-down');
                        chartHistoryChevron.classList.add('bi-chevron-up');
                    } else {
                        // 닫기
                        rowChartVisitHistoryDetail.classList.add('d-none');
                        spanChartVisitHistoryDate.classList.remove('chart-visit-selected');
                        spanChartVisitHistoryDay.classList.remove('chart-visit-selected');
                        chartHistoryChevron.classList.remove('bi-chevron-up');
                        chartHistoryChevron.classList.add('bi-chevron-down');
                    }
                };

                const spanChartVisitHistoryDoc = rowEachChartVisitHistory.querySelector('.spanChartVisitHistoryDoc');
                spanChartVisitHistoryDoc.innerText = history['hospDocDto']['name'];

                const colChartVisitHistoryDx = rowEachChartVisitHistory.querySelector('.colChartVisitHistoryDx');
                colChartVisitHistoryDx.innerText = history['hospDxDetailDto']['dx'];


                const colDxDetailBox = rowEachChartVisitHistory.querySelector('.colDxDetailBox');
                colDxDetailBox.innerHTML = '';
                const dx = history.hospDxDetailDto;
                // 주요 텍스트 필드들
                [
                    ['symptom',    '증상 :'],
                    ['history',    '병력/가족력 :'],
                    ['treat_ex',   '치료경험 :'],
                    ['medication', '복용약 :'],
                    ['exam',       '진찰 :'],
                    ['judge',      '판단 :'],
                    ['follow_plan','관찰 계획 :'],
                    ['guide',      '진료 방침 :'],
                    ['comment',    '기타 :']
                ].forEach(([key, label]) => {
                    const val = dx[key];
                    if (val != null && val !== '' && val !== 'null') {
                        appendDxDetail(label, val, colDxDetailBox);
                    }
                });


                // ▼ 수정된 처방(약) 렌더링 영역
                const colRxMeDetailBox = rowEachChartVisitHistory.querySelector('.colRxMeDetailBox');
                colRxMeDetailBox.innerHTML = '';
                const rxList = dx.hospRxDetailDto?.hospRxMeDetailDtoList || [];
                const validMeds = rxList.filter(med =>
                    med.hospMedicineDto &&
                    med.hospMedicineDto.name != null &&
                    med.hospMedicineDto.name !== '' &&
                    med.hospMedicineDto.name !== 'null'
                );
                if (validMeds.length > 0) {
                    validMeds.forEach(medList => {
                        const rowEachRxMe = document.querySelector('#template .rowEachRxMe').cloneNode(true);
                        rowEachRxMe.querySelector('.colCertainRxMeName').innerText = medList.hospMedicineDto.name;
                        rowEachRxMe.querySelector('.colRxMeCount').innerText = medList.count;
                        rowEachRxMe.querySelector('.colRxMeFreq').innerText = medList.frequency;
                        rowEachRxMe.querySelector('.colRxMeDuration').innerText = medList.duration;
                        colRxMeDetailBox.appendChild(rowEachRxMe);
                    });
                } else {
                    // 유효한 약이 없을 때
                    const rowEachRxMe = document.querySelector('#template .rowEachRxMe').cloneNode(true);
                    rowEachRxMe.querySelector('.colCertainRxMeName').innerText = '처방약이 없습니다';
                    rowEachRxMe.querySelector('.colCertainRxMeName').classList.add('light-colored');
                    rowEachRxMe.querySelector('.colRxMeCount').innerText       = '';
                    rowEachRxMe.querySelector('.colRxMeFreq').innerText        = '';
                    rowEachRxMe.querySelector('.colRxMeDuration').innerText    = '';
                    colRxMeDetailBox.appendChild(rowEachRxMe);
                }

                // ▼ 수정된 병명 렌더링 영역
                const colDxDisDetailBox = rowEachChartVisitHistory.querySelector('.colDxDisDetailBox');
                colDxDisDetailBox.innerHTML = '';
                const disList = dx.hospDxDisDetailDtoList || [];
                const validDis = disList.filter(dis =>
                    dis.hospDiseaseDto &&
                    dis.hospDiseaseDto.name != null &&
                    dis.hospDiseaseDto.name !== '' &&
                    dis.hospDiseaseDto.name !== 'null'
                );

                if (validDis.length > 0) {
                    validDis.forEach(disItem => {
                        const rowEachDxDis = document.querySelector('#template .rowEachDxDis').cloneNode(true);
                        rowEachDxDis.querySelector('.colCertainDxDisName').innerText = disItem.hospDiseaseDto.name;
                        colDxDisDetailBox.appendChild(rowEachDxDis);
                    });
                } else {
                    // 유효한 병명이 없을 때
                    const rowEachDxDis = document.querySelector('#template .rowEachDxDis').cloneNode(true);
                    rowEachDxDis.querySelector('.colCertainDxDisName').innerText = '진단 병명이 없습니다';
                    rowEachDxDis.querySelector('.colCertainDxDisName').classList.add('light-colored');
                    colDxDisDetailBox.appendChild(rowEachDxDis);
                }

                DOM.appendChild(rowEachChartVisitHistory);
            }


            if (count < listCount) {
                // console.log(count + '-' + listCount);
                const rowBorderBottomLine = document.querySelector('#template .rowBorderBottomLine').cloneNode(true);
                DOM.appendChild(rowBorderBottomLine);
                count++;
            }

        }
    }
}

const renderChart = function (patient) {
    // console.log(patient);

    fetch(`/api/hosp/exrelation/personalChart?stdId=${patient['stdId']}`)
        .then(response => response.json())
        .then(list => {
            // console.log(list);
            const chartStdId = document.getElementById('chartStdId');
            chartStdId.innerText = patient['studentNo'];

            const chartStdName = document.getElementById('chartStdName');
            chartStdName.innerText = patient['name'];

            const chartGender = document.getElementById('chartGender');
            chartGender.innerText = patient['gender'] === 'M' ? '남, ' : '여, ';

            const chartAge = document.getElementById('chartAge');
            chartAge.innerText = calculateAge(patient['birth']) + '세';

            const chartBirth = document.getElementById('chartBirth');
            chartBirth.innerText = '(' + patient['birth'] + ')';

            const chartTemperature = document.getElementById('chartTemperature');
            chartTemperature.innerText = "체온" + patient['temp'];


            const colChartVisitHistoryListBox = document.getElementById('colChartVisitHistoryListBox');
            colChartVisitHistoryListBox.innerHTML = '';

            renderVisitHistory(list, colChartVisitHistoryListBox);


        });
};

// 진단 상세 항목을 추가하는 함수
const appendDxDetail = function (label, content, DOM) {
    // 내용이 null이 아니면 추가
    if (content !== null) {
        // 템플릿에서 요소 복제
        const rowEachDx = document.querySelector("#template .rowEachDx").cloneNode(true);

        // 라벨 설정
        const colCertainDxName = rowEachDx.querySelector('.colCertainDxName');
        colCertainDxName.innerHTML = label;

        // 상세 내용 설정
        const colCertainDxDetail = rowEachDx.querySelector('.colCertainDxDetail');
        colCertainDxDetail.innerHTML = content;

        // 부모 요소에 추가
        DOM.appendChild(rowEachDx);
    }
}

function formatRelativeDate(dateString) {
    const targetDate = new Date(dateString); // 입력된 날짜 문자열로 Date 객체 생성
    const today = new Date(); // 오늘 날짜

    // 오늘 날짜에서 시간, 분, 초, 밀리초를 0으로 초기화하여 정확한 날짜만 비교
    today.setHours(0, 0, 0, 0);
    targetDate.setHours(0, 0, 0, 0);

    // 요일 배열 (0: 일요일 ~ 6: 토요일)
    const daysOfWeek = ['일', '월', '화', '수', '목', '금', '토'];
    const dayName = daysOfWeek[targetDate.getDay()]; // 대상 날짜의 요일

    // 오늘부터 대상 날짜까지의 차이 (밀리초 단위)
    const diffTime = today.getTime() - targetDate.getTime();
    // 1일의 밀리초
    const oneDay = 1000 * 60 * 60 * 24;
    // 날짜 차이 (일 단위)
    const diffDays = Math.floor(diffTime / oneDay);

    let relativeTime = '';

    if (diffDays === 0) {
        relativeTime = '오늘';
    } else if (diffDays === 1) {
        relativeTime = '어제';
    } else if (diffDays <= 6) { // 2일부터 6일까지
        relativeTime = `${diffDays}일 전`;
    } else if (diffDays <= 13) { // 7일 초과 ~ 13일 (2주 이내)
        relativeTime = '1주일 전';
    } else if (diffDays <= 20) { // 14일 초과 ~ 20일 (3주 이내)
        relativeTime = '2주 전';
    } else if (diffDays <= 27) { // 21일 초과 ~ 27일 (4주 이내)
        relativeTime = '3주 전';
    } else if (diffDays <= 364) { // 한 달 전 (대략 28일 ~ 364일)
        const diffMonths = Math.floor(diffDays / 30); // 대략적인 월 계산
        if (diffMonths <= 1) {
            relativeTime = '한 달 전';
        } else {
            relativeTime = `${diffMonths}개월 전`;
        }
    } else { // 1년 이상
        const diffYears = Math.floor(diffDays / 365); // 대략적인 년 계산
        if (diffYears <= 1) {
            relativeTime = '1년 전';
        } else {
            relativeTime = `${diffYears}년 전`;
        }
    }

    return `(${dayName} - ${relativeTime})`;
}

const calculateAge = function (birthDateString) {
    const today = new Date(); // 현재 날짜
    const birthDate = new Date(birthDateString); // 생년월일

    let age = today.getFullYear() - birthDate.getFullYear(); // 연도 차이로 1차 나이 계산
    const monthDifference = today.getMonth() - birthDate.getMonth(); // 월 차이

    // 생일이 지나지 않았거나, 생일이 이번 달이지만 아직 날짜가 오지 않았다면 1살을 뺍니다.
    if (monthDifference < 0 || (monthDifference === 0 && today.getDate() < birthDate.getDate())) {
        age--;
    }
    return age;
}
//
// const showWaitingListBtnAction = function () {
//     const colShowWaitingListBtn = document.getElementById('colShowWaitingListBtn');
//     colShowWaitingListBtn.onclick = () => {
//         renderWaitingList();
//     };
// };

const showWaitingListBtnAction = function () {
    const colShowWaitingListBtn = document.getElementById('colShowWaitingListBtn');
    colShowWaitingListBtn.onclick = () => {
        activateTab('colShowWaitingListBtn');
        renderWaitingList();
    };
};


// const showReservationListBtnAction = function () {
//     const colShowReservationListBtn = document.getElementById('colShowReservationListBtn');
//     colShowReservationListBtn.onclick = () => {
//         renderReservationList();
//     };
//
// };

const showReservationListBtnAction = function () {
    const colShowReservationListBtn = document.getElementById('colShowReservationListBtn');
    colShowReservationListBtn.onclick = () => {
        activateTab('colShowReservationListBtn');
        renderReservationList();
    };
};

const renderReservationList = function () {
    fetch(`/api/hosp/exrelation/reservationList`)
        .then(response => response.json())
        .then(list => {

            list.sort((a, b) => (a.enter === true) - (b.enter === true));

            const colWaitingListBox = document.getElementById('colWaitingListBox');
            colWaitingListBox.innerHTML = '';

            const colWaitingCount = document.getElementById('colWaitingCount');
            colWaitingCount.innerText = list.length;

            if (list.length > 0) {
                const listCount = list.length;
                let count = 1;

                const waitingCount = document.getElementById('colWaitingCount');
                waitingCount.innerText = list.length;

                for (let patient of list) {
                    const rowEachReservation = document.querySelector('#template .rowEachReservation').cloneNode(true);
                    const stdId = rowEachReservation.querySelector('.colStdId');
                    stdId.innerText = patient['studentNo'];

                    const name = rowEachReservation.querySelector('.colName');
                    name.innerText = patient['name'];
                    name.onclick = () => {
                        renderModalPersonalChart(patient);
                    };

                    const gender = rowEachReservation.querySelector('.colGender');
                    gender.innerText = patient['gender'] === 'M' ? '남' : '여';

                    const age = rowEachReservation.querySelector('.colAge');
                    age.innerText = calculateAge(patient['birth']) + '세';

                    const comment = rowEachReservation.querySelector('.colPTComment');
                    comment.innerText = patient['comment'];

                    const isEnter = rowEachReservation.querySelector('.colIsEnter');
                    isEnter.innerHTML = patient['enter'] === true ? '진료완료' : '';
                    // if (patient['enter'] === true) {
                    //     // isEnter.innerText = '진료중';
                    //        renderChart(patient);
                    //     roomEmpty = false;
                    // } else {
                    //     // isEnter.innerText = '대기';
                    //     if (roomEmpty === undefined) {
                    //         roomEmpty = true;
                    //     }
                    // }

                    const er = rowEachReservation.querySelector('.colEr');
                    if (patient['er'] === true) {
                        er.innerText = '긴급';
                    }

                    // const waitingBtn = rowEachReservation.querySelector('.waitingBtn');
                    // waitingBtn.onclick = () => {
                    //     roomEmpty = true;
                    //     waitingBtnAction(patient['id'])
                    // }

                    // const treatBtn = rowEachReservation.querySelector('.treatBtn');
                    // treatBtn.onclick = () => {
                    //     if (roomEmpty === true) {
                    //         roomEmpty = false;
                    //         treatBtnAction(patient['id'], patient['stdId']);
                    //     } else {
                    //         alert("진료 중인 환자가 있습니다");
                    //         // console.log("진료실에 사람이 있습니다");
                    //     }
                    // };

                    // if (patient['enter'] === true) {
                    // 진료 중이면 맨 위로
                    // colWaitingListBox.prepend(rowEachReservation);
                    // } else {
                    // 대기 중이면 아래로
                    colWaitingListBox.appendChild(rowEachReservation);
                    // }

                    if (count < listCount) {
                        // console.log(count + '-' + listCount);
                        const rowBorderBottomLine = document.querySelector('#template .rowBorderBottomLine').cloneNode(true);
                        colWaitingListBox.appendChild(rowBorderBottomLine);
                        count++;
                    }
                }

            } else {
                const rowEmptyWaiting = document.querySelector('#template .rowEmptyWaiting').cloneNode(true);
                const colEmptyWaitingComment = rowEmptyWaiting.querySelector('.colEmptyWaitingComment');
                colEmptyWaitingComment.innerText = "예약자 환자가 없습니다";
                colWaitingListBox.appendChild(rowEmptyWaiting);
            }

        });
};

// const showVisitedListBtnAction = function () {
//     const colShowVisitedListBtn = document.getElementById('colShowVisitedListBtn');
//     colShowVisitedListBtn.onclick = () => {
//         renderVisitedList();
//     };
// };


const showVisitedListBtnAction = function () {
    const colShowVisitedListBtn = document.getElementById('colShowVisitedListBtn');
    colShowVisitedListBtn.onclick = () => {
        activateTab('colShowVisitedListBtn');
        renderVisitedList();
    };
};

const renderVisitedList = function () {
    fetch(`/api/hosp/exrelation/personalSequence`)
        .then(response => response.json())
        .then(list => {

            const visitedList = list.filter(item =>
                item['hospDxDetailDto'] &&
                item['hospDxDetailDto']['id'] !== 0 &&
                item['hospDxDetailDto']['hospReceiptDetailDto'] &&
                item['hospDxDetailDto']['hospReceiptDetailDto']['id'] !== 0
            );

            // console.log(visitedList);

            const colWaitingListBox = document.getElementById('colWaitingListBox');
            colWaitingListBox.innerHTML = '';

            const colWaitingCount = document.getElementById('colWaitingCount');
            colWaitingCount.innerText = list.length;

            if (visitedList.length > 0) {
                const listCount = visitedList.length;
                let count = 1;

                const waitingCount = document.getElementById('colWaitingCount');
                waitingCount.innerText = visitedList.length;

                for (let patient of visitedList) {
                    const rowEachVisited = document.querySelector('#template .rowEachVisited').cloneNode(true);
                    const stdId = rowEachVisited.querySelector('.colStdId');
                    stdId.innerText = patient['studentNo'];

                    const name = rowEachVisited.querySelector('.colName');
                    name.innerText = patient['name'];
                    name.onclick = () => {
                        renderModalPersonalChart(patient);
                    };

                    const gender = rowEachVisited.querySelector('.colGender');
                    gender.innerText = patient['gender'] === 'M' ? '남' : '여';

                    const age = rowEachVisited.querySelector('.colAge');
                    age.innerText = calculateAge(patient['birth']) + '세';

                    const comment = rowEachVisited.querySelector('.colPTComment');
                    comment.innerText = patient['comment'];

                    // const isEnter = rowEachVisited.querySelector('.btnIsEnter');
                    // isEnter.innerHTML = "";
                    // if (patient['enter'] === true) {
                    //     // isEnter.innerText = '진료중';
                    //     renderChart(patient);
                    //     roomEmpty = false;
                    // } else {
                    //     // isEnter.innerText = '대기';
                    //     if (roomEmpty === undefined) {
                    //         roomEmpty = true;
                    //     }
                    // }

                    const er = rowEachVisited.querySelector('.colEr');
                    if (patient['er'] === true) {
                        er.innerText = '긴급';
                    }

                    // const waitingBtn = rowEachVisited.querySelector('.waitingBtn');
                    // waitingBtn.onclick = () => {
                    //     roomEmpty = true;
                    //     waitingBtnAction(patient['id'])
                    // }
                    //
                    // const treatBtn = rowEachVisited.querySelector('.treatBtn');
                    // treatBtn.onclick = () => {
                    //     if (roomEmpty === true) {
                    //         roomEmpty = false;
                    //         treatBtnAction(patient['id'], patient['stdId']);
                    //     } else {
                    //         alert("진료 중인 환자가 있습니다");
                    //         // console.log("진료실에 사람이 있습니다");
                    //     }
                    // };

                    // if (patient['enter'] === true) {
                    // 진료 중이면 맨 위로
                    // colWaitingListBox.prepend(rowEachVisited);
                    // } else {
                    // 대기 중이면 아래로
                    colWaitingListBox.appendChild(rowEachVisited);
                    // }

                    if (count < listCount) {
                        // console.log(count + '-' + listCount);
                        const rowBorderBottomLine = document.querySelector('#template .rowBorderBottomLine').cloneNode(true);
                        colWaitingListBox.appendChild(rowBorderBottomLine);
                        count++;
                    }
                }

            } else {
                const rowEmptyWaiting = document.querySelector('#template .rowEmptyWaiting').cloneNode(true);
                const colEmptyWaitingComment = rowEmptyWaiting.querySelector('.colEmptyWaitingComment');
                colEmptyWaitingComment.innerText = "방문한 환자가 없습니다";

                colWaitingListBox.appendChild(rowEmptyWaiting);
            }


        });

};

/**
 * 방향키 네비게이션이 깜빡이지 않도록 개선된 attachAutocomplete
 *
 * @param {string} inputId    - 입력창 ID
 * @param {string} apiPath    - '/api/... ?query=' 형태의 엔드포인트
 * @param {function(Object)} onSelect - 선택 시 호출되는 콜백(item:{id,name})
 */
function attachAutocomplete(inputId, apiPath, onSelect) {
    const inputEl = document.getElementById(inputId);
    inputEl.parentNode.style.position = 'relative';

    // 드롭다운 박스
    const box = document.createElement('div');
    box.className = 'list-group position-absolute w-100';
    box.style.top    = `${inputEl.offsetHeight}px`;
    box.style.zIndex = '1000';
    inputEl.parentNode.appendChild(box);

    // 선택된 항목이 들어갈 리스트 컨테이너
    // (inputId 에 따라 적절한 리스트를 참조)
    const listContainer = document.getElementById(
        inputId === 'diagnosisInput' ? 'diagnosisList'
            : inputId === 'medicineInput'   ? 'medicineList'
                : ''
    );

    let timer, items = [], focused = -1, skipInput = false;

    // 문자 입력 디바운스
    inputEl.addEventListener('input', () => {
        if (skipInput) { skipInput = false; return; }
        clearTimeout(timer);
        box.innerHTML = '';
        const q = inputEl.value.trim();
        if (!q) return;
        timer = setTimeout(() => {
            fetch(apiPath + encodeURIComponent(q), { method: 'GET' })
                .then(r => r.ok ? r.json() : Promise.reject(r.status))
                .then(arr => {
                    // 서버에서 받은 전체 배열
                    items = arr.filter(it =>
                        it.name.toLowerCase().includes(q.toLowerCase())
                    );
                    renderDropdown();
                })
                .catch(console.error);
        }, 300);
    });

    // 화살표 / Enter 키 네비게이션
    inputEl.addEventListener('keydown', e => {
        const links = box.querySelectorAll('a');
        if (e.key === 'ArrowDown' && links.length) {
            e.preventDefault(); skipInput = true;
            focused = Math.min(focused+1, links.length-1);
            highlight(focused);
        }
        else if (e.key === 'ArrowUp' && links.length) {
            e.preventDefault(); skipInput = true;
            focused = Math.max(focused-1, 0);
            highlight(focused);
        }
        else if (e.key === 'Enter') {
            e.preventDefault();
            if (focused >= 0 && links[focused]) links[focused].click();
        }
    });

    // 포커스 아웃 시 드롭다운 지우기
    inputEl.addEventListener('blur', () => {
        setTimeout(() => box.innerHTML = '', 200);
    });

    function renderDropdown() {
        box.innerHTML = '';
        focused = -1;

        // 1) 이미 선택된 항목들의 ID 집합
        const selectedIds = new Set(
            Array.from(listContainer.children)
                .map(row => row.dataset.id)
        );

        // 2) 필터링 후 렌더
        items
            .filter(item => !selectedIds.has(String(item.id)))
            .forEach(item => {
                const a = document.createElement('a');
                a.href = '#';
                a.className = 'list-group-item list-group-item-action py-1';
                a.textContent = item.name;
                a.addEventListener('click', ev => {
                    ev.preventDefault();
                    onSelect(item);
                    box.innerHTML = '';
                    inputEl.value = '';
                });
                box.appendChild(a);
            });
    }

    function highlight(idx) {
        const links = box.querySelectorAll('a');
        links.forEach((a,i) => {
            a.classList.toggle('active', i===idx);
            if (i===idx) a.scrollIntoView({ block: 'nearest' });
        });
    }
}



const activateTab = function (clickedId) {
    document.querySelectorAll('.patient-tab').forEach(tab => {
        tab.classList.remove('active');
    });
    document.getElementById(clickedId).classList.add('active');
};



document.querySelectorAll(".colChartHistoryChevron").forEach(chevron => {
    chevron.addEventListener("click", () => {
        const container = chevron.closest(".rowEachChartVisitHistory");
        const dateSpan = container.querySelector(".spanChartVisitHistoryDate");
        const daySpan = container.querySelector(".spanChartVisitHistoryDay");
        const detailRow = container.querySelector(".rowChartVisitHistoryDetail");
        const icon = chevron.querySelector("i");

        // `d-none` 클래스를 토글(toggle)하여 상세 정보를 숨기거나 표시
        const isHidden = detailRow.classList.toggle("d-none");

        if (isHidden) {
            // 닫힐 때
            dateSpan.classList.remove("chart-visit-selected");
            daySpan.classList.remove("chart-visit-selected");
            icon.classList.replace("bi-chevron-up", "bi-chevron-down");
        } else {
            // 열릴 때
            dateSpan.classList.add("chart-visit-selected");
            daySpan.classList.add("chart-visit-selected");
            icon.classList.replace("bi-chevron-down", "bi-chevron-up");
        }
    });
});

// 초기 렌더링 시 닫혀있는 항목은 파란색 제거
document.querySelectorAll(".rowEachChartVisitHistory").forEach(container => {
    const detailRow = container.querySelector(".rowChartVisitHistoryDetail");
    const dateSpan = container.querySelector(".spanChartVisitHistoryDate");
    const daySpan = container.querySelector(".spanChartVisitHistoryDay");

    if (detailRow.classList.contains("d-none")) {
        dateSpan.classList.remove("chart-visit-selected");
        daySpan.classList.remove("chart-visit-selected");
    }
});

/**
 * 현재 날짜와 시간을 가져와서 특정 요소에 표시하는 함수
 */
const updateCurrentDateTime = function() {
    const dateTimeElement = document.getElementById('currentTime');

    // 요소가 존재하고, d-none 클래스를 가지고 있는지 확인 (필요에 따라)
    if (dateTimeElement) {
        // d-none 클래스를 제거하여 요소를 보이게 함
        // dateTimeElement.classList.remove('d-none');

        const now = new Date();
        const year = now.getFullYear();
        const month = String(now.getMonth() + 1).padStart(2, '0');
        const day = String(now.getDate()).padStart(2, '0');
        const hours = String(now.getHours()).padStart(2, '0');
        const minutes = String(now.getMinutes()).padStart(2, '0');

        const formattedDateTime = `${year}-${month}-${day} - ${hours}:${minutes}`;

        dateTimeElement.textContent = formattedDateTime;
    }
};