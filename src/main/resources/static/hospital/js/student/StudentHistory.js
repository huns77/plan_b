window.addEventListener("DOMContentLoaded", () => {
    reservationCheck();
    renderStudentChart();
});

const renderStudentChart = () => {
    fetch(`/api/hosp/std/studentChart`)
        .then(res => res.json())
        .then(list => {
            const emptyChart = document.getElementById('emptyChartRow');
            const existChart = document.getElementById('existChartRow');
            const box = document.getElementById('colTreatHistoryListBox');

            if (list.length > 0) {
                emptyChart.classList.add('d-none');
                existChart.classList.remove('d-none');
                box.innerHTML = '';
                list.forEach(chart => {
                    const row = document.querySelector('#template .rowEachTreat').cloneNode(true);
                    row.querySelector('.stdName').innerText = chart.name;
                    row.querySelector('.stdNo').innerText   = chart.studentNo;
                    row.querySelector('.docName').innerText = chart.hospDocDto.name;
                    row.querySelector('.resDate').innerText = chart.hospDxDetailDto.createdAt.substr(0,10);
                    row.querySelector('.resTime').innerText = chart.hospDxDetailDto.createdAt.substr(11,5);
                    row.querySelector('.resComment').innerText = chart.comment;
                    row.querySelector('.chartDetailBtn').onclick = () => popupModal(chart);
                    box.append(row);
                });
            } else {
                emptyChart.classList.remove('d-none');
                existChart.classList.add('d-none');
            }
        });
};

const renderReservation = () => {
    fetch(`/api/hosp/std/reservationCheck`)
        .then(res => res.json())
        .then(list => {
            const emptyRes = document.getElementById('emptyReservationRow');
            const existRes = document.getElementById('existReservationRow');
            const box = document.getElementById('colReservationListBox');


            if (list.length > 0) {
                emptyRes.classList.add('d-none');
                existRes.classList.remove('d-none');
                box.innerHTML = '';
                list.forEach(resv => {
                    const row = document.querySelector('#template .rowEachReservation').cloneNode(true);
                    row.querySelector('.stdName').innerText = resv.name;
                    row.querySelector('.stdNo').innerText   = resv.studentNo;
                    row.querySelector('.docName').innerText = resv.hospResTimeDetailDto.hospDocDto.name;
                    row.querySelector('.resDate').innerText = resv.hospResTimeDetailDto.date;
                    row.querySelector('.resTime').innerText = resv.hospResTimeDetailDto.time.substr(0,5);
                    row.querySelector('.resComment').innerText = resv.comment;
                    row.querySelector('.reservationCancelBtn').onclick = () => {
                        if (confirm('정말 예약을 취소하시겠습니까?')) cancelReservation(resv.id);
                    };
                    box.append(row);
                });
            } else {
                emptyRes.classList.remove('d-none');
                existRes.classList.add('d-none');
            }
        });
};

function popupModal(chart) {
    // 기본정보
    document.getElementById('modalPatientName').innerText = chart.name;
    document.getElementById('modalDoctorName').innerText  = chart.hospDocDto.name;
    document.getElementById('modalPatientTemp').innerText = chart.temp;

    // 진단 정보
    const dx = chart.hospDxDetailDto;
    const dxSec = document.getElementById('modalDxSection');
    if (dx) {
        dxSec.classList.remove('d-none');
        [
            { key:'symptom',    grp:'modalSymptomGroup',    val:'modalSymptom' },
            { key:'history',    grp:'modalHistoryGroup',    val:'modalHistory' },
            { key:'judge',      grp:'modalJudgeGroup',      val:'modalJudge' },
            { key:'dx',         grp:'modalDxGroup',         val:'modalDx' },
            { key:'guide',      grp:'modalGuideGroup',      val:'modalGuide' },
            { key:'followPlan', grp:'modalFollowPlanGroup', val:'modalFollowPlan' },
            { key:'comment',    grp:'modalDxCommentGroup',  val:'modalDxComment' }
        ].forEach(({key, grp, val}) => {
            const v = dx[key];
            const g = document.getElementById(grp);
            const e = document.getElementById(val);

            // v가 null, 빈 문자열, 혹은 "null" 문자열이면 숨기고,
            // 그렇지 않으면 보이도록 조건 강화
            if (v != null && v !== '' && v.toLowerCase() !== 'null') {
                g.classList.remove('d-none');
                e.innerText = v;
            } else {
                g.classList.add('d-none');
            }
        });
    } else {
        dxSec.classList.add('d-none');
    }

    // 처방 정보
    const rx = dx && dx.hospRxDetailDto;
    const rxSec = document.getElementById('modalRxSection');
    if (rx && Array.isArray(rx.hospRxMeDetailDtoList) && rx.hospRxMeDetailDtoList.length > 0) {
        const list = document.getElementById('modalRxMeList');
        list.innerHTML = '';

        let hasValidMedicine = false;

        rx.hospRxMeDetailDtoList.forEach(item => {
            const med = item.hospMedicineDto;
            const medName = med?.name?.toLowerCase();

            // 유효한 약명인지 확인 (null, 빈 문자열, "null" 문자열 거름)
            if (medName && medName !== 'null') {
                hasValidMedicine = true;

                const div = document.createElement('div');
                div.className = 'list-group-item';
                div.innerHTML = `
                <strong>${med.name}</strong>
                <div>횟수: ${item.frequency} / 일일 ${item.count}회 / ${item.duration}일</div>
                <div>주의사항: ${item.caution || '-'}</div>`;
                list.append(div);
            }
        });

        if (hasValidMedicine) {
            rxSec.classList.remove('d-none');
        } else {
            rxSec.classList.add('d-none');
        }
    } else {
        rxSec.classList.add('d-none');
    }

    // 영수증 정보
    const rec = dx?.hospDxDetailDto?.hospReceiptDetailDto;
    const recSec = document.getElementById('modalReceiptSection');

    const amountValid = rec?.amount != null && rec.amount !== '' && rec.amount.toLowerCase?.() !== 'null';
    const methodValid = rec?.hospPaymentDto?.method != null && rec.hospPaymentDto.method !== '' && rec.hospPaymentDto.method.toLowerCase?.() !== 'null';

    if (rec && (amountValid || methodValid)) {
        recSec.classList.remove('d-none');
        document.getElementById('modalReceiptAmount').innerText  = amountValid ? rec.amount : '-';
        document.getElementById('modalPaymentMethod').innerText = methodValid ? rec.hospPaymentDto.method : '-';
    } else {
        recSec.classList.add('d-none');
    }

    // 모달 보여주기
    bootstrap.Modal.getOrCreateInstance(
        document.getElementById('modalForStdReservation')
    ).show();
}

const cancelReservation = id => {
    fetch(`/api/hosp/std/cancelReservation?id=${id}`)
        .then(r => r.json())
        .then(() => location.reload());
};

async function reservationCheck() {
    if (!(await checkSession())) {
        const cur = location.pathname + location.search;
        alert("로그인이 필요합니다.");
        return location.href = `/portal/studentLoginPage?redirectUrl=${encodeURIComponent(cur)}`;
    }
    renderReservation();
}

async function checkSession() {
    try {
        const r = await fetch('/api/hosp/std/loginInfo');
        return r.ok;
    } catch {
        return false;
    }
}
