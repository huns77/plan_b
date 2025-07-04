window.addEventListener("DOMContentLoaded", () => {
    reservationCheck();
    renderStudentChart();
});

function setupBootstrapPagination(list, pageSize, listContainer, pageContainer, renderRow) {
    let currentPage = 1;
    const totalPages = () => Math.ceil(list.length / pageSize);

    function renderPage(page) {
        currentPage = page;
        listContainer.innerHTML = '';
        const start = (page - 1) * pageSize;
        list.slice(start, start + pageSize)
            .forEach(item => renderRow(item, listContainer));
        renderControls();
    }

    function renderControls() {
        pageContainer.innerHTML = '';
        if (list.length <= pageSize) return;  // threshold: hide when ≤ pageSize

        const ul = document.createElement('ul');
        ul.className = 'pagination';

        // ◀ 이전
        const prevLi = document.createElement('li');
        prevLi.className = 'page-item' + (currentPage === 1 ? ' disabled' : '');
        prevLi.innerHTML = `<a class="page-link" href="#">‹</a>`;
        prevLi.addEventListener('click', e => {
            e.preventDefault();
            if (currentPage > 1) renderPage(currentPage - 1);
        });
        ul.appendChild(prevLi);

        // 페이지 번호
        for (let i = 1; i <= totalPages(); i++) {
            const li = document.createElement('li');
            li.className = 'page-item' + (i === currentPage ? ' active' : '');
            li.innerHTML = `<a class="page-link" href="#">${i}</a>`;
            li.addEventListener('click', e => {
                e.preventDefault();
                renderPage(i);
            });
            ul.appendChild(li);
        }

        // 다음 ▶
        const nextLi = document.createElement('li');
        nextLi.className = 'page-item' + (currentPage === totalPages() ? ' disabled' : '');
        nextLi.innerHTML = `<a class="page-link" href="#">›</a>`;
        nextLi.addEventListener('click', e => {
            e.preventDefault();
            if (currentPage < totalPages()) renderPage(currentPage + 1);
        });
        ul.appendChild(nextLi);

        pageContainer.appendChild(ul);
    }

    // 최초 렌더
    renderPage(1);
}

function renderReservationRow(resv, container) {
    const row = document.querySelector('#template .rowEachReservation')
        .cloneNode(true);
    row.querySelector('.stdName').innerText = resv.name;
    row.querySelector('.stdNo').innerText   = resv.studentNo;
    row.querySelector('.docName').innerText = resv.hospResTimeDetailDto.hospDocDto.name;
    row.querySelector('.resDate').innerText = resv.hospResTimeDetailDto.date;
    row.querySelector('.resTime').innerText = resv.hospResTimeDetailDto.time.substr(0,5);
    row.querySelector('.resComment').innerText = resv.comment;
    row.querySelector('.reservationCancelBtn')
        .onclick = () => {
        if (confirm('정말 예약을 취소하시겠습니까?'))
            cancelReservation(resv.id);
    };
    container.appendChild(row);
}

/** 진료 기록 한 행 생성 */
function renderTreatHistoryRow(chart, container) {
    const row = document.querySelector('#template .rowEachTreat')
        .cloneNode(true);
    row.querySelector('.stdName').innerText = chart.name;
    row.querySelector('.stdNo').innerText   = chart.studentNo;
    row.querySelector('.docName').innerText = chart.hospDocDto.name;
    row.querySelector('.resDate').innerText = chart.hospDxDetailDto.createdAt.substr(0,10);
    row.querySelector('.resTime').innerText = chart.hospDxDetailDto.createdAt.substr(11,5);
    row.querySelector('.resComment').innerText = chart.comment;
    row.querySelector('.chartDetailBtn')
        .onclick = () => popupModal(chart);
    container.appendChild(row);
}

const renderReservation = () => {
    fetch(`/api/hosp/std/reservationCheck`)
        .then(res => res.json())
        .then(list => {
            const emptyRes = document.getElementById('emptyReservationRow');
            const existRes = document.getElementById('existReservationRow');
            const box = document.getElementById('colReservationListBox');
            const pageNav = document.getElementById('reservationPagination');

            if (list.length > 0) {
                emptyRes.classList.add('d-none');
                existRes.classList.remove('d-none');
                // Bootstrap 페이징 적용
                setupBootstrapPagination(
                    list,
                    3,
                    box,
                    pageNav,
                    renderReservationRow
                );
            } else {
                emptyRes.classList.remove('d-none');
                existRes.classList.add('d-none');
            }
        });
};

// 진료 기록 (5개 단위, 6개부터 버튼 표시)
const renderStudentChart = () => {
    fetch(`/api/hosp/std/studentChart`)
        .then(res => res.json())
        .then(list => {
            const emptyChart = document.getElementById('emptyChartRow');
            const existChart = document.getElementById('existChartRow');
            const box = document.getElementById('colTreatHistoryListBox');
            const pageNav = document.getElementById('treatHistoryPagination');

            if (list.length > 0) {
                emptyChart.classList.add('d-none');
                existChart.classList.remove('d-none');
                setupBootstrapPagination(
                    list,
                    5,
                    box,
                    pageNav,
                    renderTreatHistoryRow
                );
            } else {
                emptyChart.classList.remove('d-none');
                existChart.classList.add('d-none');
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
<!--                <div>주의사항: ${item.caution || '-'}</div>-->`;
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
