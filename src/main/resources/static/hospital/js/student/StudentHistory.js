window.addEventListener("DOMContentLoaded", () => {
    reservationCheck();
    renderStudentChart();
});

const renderStudentChart = function () {
    fetch(`/api/hosp/std/studentChart`)
        .then(response => response.json())
        .then(list => {

            console.log(list.length);

            if (list.length > 0) {

                const emptyChartRow = document.getElementById('emptyChartRow');
                emptyChartRow.classList.add('d-none');

                const existChartRow = document.getElementById('existChartRow');
                existChartRow.classList.remove('d-none');

                const colTreatHistoryListBox = document.getElementById('colTreatHistoryListBox');
                colTreatHistoryListBox.innerHTML = '';

                for (let chart of list) {
                    const rowEachTreat = document.querySelector('#template .rowEachTreat').cloneNode(true);

                    const stdName = rowEachTreat.querySelector('.stdName');
                    stdName.innerText = chart['name'];

                    const stdNo = rowEachTreat.querySelector('.stdNo');
                    stdNo.innerText = chart['studentNo'];

                    const docName = rowEachTreat.querySelector('.docName');
                    docName.innerText = chart['hospDocDto']['name'];

                    const resDate = rowEachTreat.querySelector('.resDate');
                    resDate.innerText = chart['hospDxDetailDto']['createdAt'].substring(0,10);

                    const resTime = rowEachTreat.querySelector('.resTime');
                    resTime.innerText = chart['hospDxDetailDto']['createdAt'].substring(11,16);

                    const resComment = rowEachTreat.querySelector('.resComment');
                    resComment.innerText = chart['comment'];

                    const chartDetailBtn = rowEachTreat.querySelector('.chartDetailBtn');
                    chartDetailBtn.onclick = () => {
                        popupModal(chart);
                    };

                    colTreatHistoryListBox.appendChild(rowEachTreat);
                }
            } else {
                const emptyChartRow = document.getElementById('emptyChartRow');
                emptyChartRow.classList.remove('d-none');

                const existChartRow = document.getElementById('existChartRow');
                existChartRow.classList.add('d-none');

            }

        });
};

const renderReservation = function () {
    fetch(`/api/hosp/std/reservationCheck`)
        .then(response => response.json())
        .then(list => {

            console.log(list.length);

            if (list.length > 0) {

                const emptyReservationRow = document.getElementById('emptyReservationRow');
                emptyReservationRow.classList.add('d-none');

                const existReservationRow = document.getElementById('existReservationRow');
                existReservationRow.classList.remove('d-none');

                const colReservationListBox = document.getElementById('colReservationListBox');
                colReservationListBox.innerHTML = '';

                for (let res of list) {
                    const rowEachReservation = document.querySelector('#template .rowEachReservation').cloneNode(true);

                    const stdName = rowEachReservation.querySelector('.stdName');
                    stdName.innerText = res['name'];

                    const stdNo = rowEachReservation.querySelector('.stdNo');
                    stdNo.innerText = res['studentNo'];

                    const docName = rowEachReservation.querySelector('.docName');
                    docName.innerText = res['hospResTimeDetailDto']['hospDocDto']['name'];

                    const resDate = rowEachReservation.querySelector('.resDate');
                    resDate.innerText = res['hospResTimeDetailDto']['date'];

                    const resTime = rowEachReservation.querySelector('.resTime');
                    resTime.innerText = res['hospResTimeDetailDto']['time'].substring(0, 5);

                    const resComment = rowEachReservation.querySelector('.resComment');
                    resComment.innerText = res['comment'];

                    const reservationCancelBtn = rowEachReservation.querySelector('.reservationCancelBtn');
                    reservationCancelBtn.onclick = () => {
                        if (confirm('정말 예약을 취소하시겠습니까?')) {
                            cancelReservation(res['id']);
                        }
                    };

                    colReservationListBox.appendChild(rowEachReservation);
                }
            } else {
                const emptyReservationRow = document.getElementById('emptyReservationRow');
                emptyReservationRow.classList.remove('d-none');

                const existReservationRow = document.getElementById('existReservationRow');
                existReservationRow.classList.add('d-none');

            }

        });
};

function popupModal(chart) {
    // 1) 기본정보
    document.getElementById('modalPatientName').innerText = chart.name;
    document.getElementById('modalDoctorName').innerText  = chart.hospDocDto.name;
    document.getElementById('modalPatientTemp').innerText  = chart.temp;

    // 2) 진단부
    const dx = chart.hospDxDetailDto;
    if (dx) {
        document.getElementById('modalDxSection').classList.remove('d-none');
        document.getElementById('modalSymptom').innerText    = dx.symptom || '-';
        document.getElementById('modalHistory').innerText    = dx.history || '-';
        document.getElementById('modalJudge').innerText      = dx.judge   || '-';
        document.getElementById('modalDx').innerText         = dx.dx      || '-';
        document.getElementById('modalGuide').innerText      = dx.guide   || '-';
        document.getElementById('modalFollowPlan').innerText = dx.followPlan || '-';
        document.getElementById('modalDxComment').innerText  = dx.comment || '-';
    } else {
        document.getElementById('modalDxSection').classList.add('d-none');
    }

    // 3) 처방부
    const rx = dx && dx.hospRxDetailDto;
    const rxSection = document.getElementById('modalRxSection');
    const rxList    = document.getElementById('modalRxMeList');
    if (rx) {
        rxSection.classList.remove('d-none');
        // document.getElementById('modalRxComment').innerText = rx.comment || '-';

        // 목록 초기화
        rxList.innerHTML = '';
        rx.hospRxMeDetailDtoList.forEach(item => {
            const med = item.hospMedicineDto;
            const entry = document.createElement('div');
            entry.className = 'list-group-item';
            entry.innerHTML = `
        <strong>${med.name}</strong>
        <div>횟수: ${item.frequency} / 일일 ${item.count}회 / ${item.duration}일</div>
        <div>주의사항: ${item.caution || '-'}</div>
      `;
            rxList.appendChild(entry);
        });
    } else {
        rxSection.classList.add('d-none');
    }

    // 4) 영수증부
    const rec = chart.hospDxDetailDto && chart.hospDxDetailDto.hospReceiptDetailDto;
    const pay = rec && rec.hospPaymentDto;
    const recSection = document.getElementById('modalReceiptSection');
    if (rec) {
        recSection.classList.remove('d-none');
        document.getElementById('modalReceiptAmount').innerText   = rec.amount;
        document.getElementById('modalPaymentMethod').innerText  = pay && pay.method ? pay.method : '–';
    } else {
        recSection.classList.add('d-none');
    }

    // 5) 마지막으로 모달 띄우기
    bootstrap.Modal.getOrCreateInstance(
        document.getElementById('modalForStdReservation')
    ).show();
}

const cancelReservation = function (id) {
    // console.log(id);



    fetch(`/api/hosp/std/cancelReservation?id=${id}`)
        .then(response => response.json())
        .then(json => {
            location.reload();
        });

};


// 9) 예약하기 클릭 → 모달 팝업 or 로그인
async function reservationCheck() {
    // if (!lastSelectedDate || !selectedBtn) return;
    if (!await checkSession()) {
        const cur = window.location.pathname + window.location.search;
        alert("로그인이 필요합니다.");
        return window.location.href = `/portal/studentLoginPage?redirectUrl=${encodeURIComponent(cur)}`;
    }

    renderReservation();

}

// 11) 세션 검사
async function checkSession() {
    try {
        const r = await fetch('/api/hosp/std/loginInfo');
        return r.ok;
    } catch {
        return false;
    }
}


