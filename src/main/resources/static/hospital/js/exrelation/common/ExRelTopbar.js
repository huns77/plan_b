// ExRelTopbar.js

window.addEventListener("DOMContentLoaded", () => {
    registerBtnAction();
    registerModalSubmitAction();
    modalReset();
    initStudentSearch();
});

const registerModalSubmitAction = function () {
    const submitRegister = document.getElementById('submitRegister');
    submitRegister.onclick = () => {
        registerPt();
    };
};

const modalReset = function () {
    const modalEl = document.getElementById('modalRegisterPt');
    modalEl.addEventListener('hidden.bs.modal', () => {
        const form = modalEl.querySelector('#registerForm');
        if (form) {
            form.reset();
            return;
        }
        modalEl.querySelectorAll('input, textarea, select').forEach(el => {
            if (el.tagName === 'SELECT') el.selectedIndex = 0;
            else el.value = '';
        });
    });
};

// 모달 숨기기 함수
const hideModal = function () {
    const modalEl = document.getElementById('modalRegisterPt');
    const modal   = bootstrap.Modal.getInstance(modalEl);
    if (modal) modal.hide();
};

const registerPt = function () {
    const patientName    = document.getElementById('patientName').value;
    const patientStdNo   = document.getElementById('patientStdNo').value;
    const patientComment = document.getElementById('patientComment').value;
    const patientTempVal = parseFloat(document.getElementById('patientTemp').value);
    const patientIsEr    = document.getElementById('patientIsEr').value === 'true';

    const patient = {
        name:      patientName,
        studentNo: patientStdNo,
        comment:   patientComment,
        docId:     3,
        temp:      patientTempVal,
        er:        patientIsEr
    };

    fetch(`/api/hosp/exrelation/registerPatient`, {
        method:  'POST',
        headers: { "Content-Type": "application/json" },
        body:    JSON.stringify(patient)
    })
        .then(response => response.json())
        .then(json => {
            if (json.result) {
                // 1) 모달 숨기기
                hideModal();
                // 2) 성공 메시지
                alert('환자 방문 접수가 완료되었습니다.');
                // 3) 페이지 새로고침 또는 필요 시 데이터 리로딩
                location.reload();
            } else {
                alert("학번과 이름을 정확히 입력해주세요");
            }
        })
        .catch(err => {
            console.error(err);
            alert("등록 중 오류가 발생했습니다.");
        });
};

const registerBtnAction = function () {
    document.getElementById('registerBtn')
        .addEventListener('click', () => {
            makeDate();
            popupModal();
        });
};

const popupModal = function () {
    bootstrap.Modal
        .getOrCreateInstance(document.getElementById('modalRegisterPt'))
        .show();
};

const makeDate = function () {
    const today = new Date();
    const yyyy = today.getFullYear();
    const mm   = String(today.getMonth()+1).padStart(2,'0');
    const dd   = String(today.getDate()).padStart(2,'0');
    document.getElementById('registerDate').innerText = `${yyyy}-${mm}-${dd}`;
};

function initStudentSearch() {
    const form     = document.getElementById('searchForm');
    const input    = document.getElementById('searchStudent');
    const dropdown = document.getElementById('searchDropdown');

    async function performSearch(q) {
        if (!q) {
            dropdown.classList.add('d-none');
            return;
        }
        try {
            const res     = await fetch(`/api/hosp/exrelation/searchStudent?str=${encodeURIComponent(q)}`);
            const data    = await res.json();
            const list    = Array.isArray(data) ? data : [data];
            dropdown.innerHTML = '';
            list.forEach(s => {
                const li = document.createElement('li');
                li.className   = 'list-group-item list-group-item-action';
                li.textContent = `${s.name} (${s.studentNo})`;
                li.dataset.id  = s.id;
                dropdown.append(li);
            });
            dropdown.classList.toggle('d-none', list.length === 0);
        } catch (err) {
            console.error('학생 검색 실패', err);
        }
    }

    // 오직 Enter 키로만 검색이 실행되도록
    form.addEventListener('submit', e => {
        e.preventDefault();
        performSearch(input.value.trim());
    });
    input.addEventListener('keydown', e => {
        if (e.key === 'Enter' && !e.isComposing) {
            e.preventDefault();
            performSearch(input.value.trim());
        }
    });

    // 드롭다운의 li 클릭 시 바로 모달 호출
    dropdown.addEventListener('click', async e => {
        if (e.target.tagName !== 'LI') return;
        e.preventDefault();

        const studentId   = e.target.dataset.id;
        const fullText    = e.target.textContent;
        const namePart    = fullText.split('(')[0].trim();
        const studentNo   = fullText.match(/\((.*)\)/)[1];

        dropdown.classList.add('d-none');

        // 예약 조회 & 진료 기록 조회 후 모달 표시
        await fetchReservationAndChart(studentId, namePart, studentNo);
        bootstrap.Modal
            .getOrCreateInstance(document.getElementById('modalStudentInfo'))
            .show();
    });
}

async function fetchReservationAndChart(studentId, studentName, studentNo) {
    const [reservations, charts] = await Promise.all([
        fetch(`/api/hosp/exrelation/reservationCheck?id=${studentId}`).then(r => r.json()),
        fetch(`/api/hosp/exrelation/studentChart?id=${studentId}`).then(r => r.json())
    ]);

    // 모달 타이틀 설정
    document.getElementById('modalStudentInfoLabel')
        .innerText = `${studentName} (${studentNo})`;

    // 예약 항목 렌더
    const resContainer = document.getElementById('modalReservationList');
    resContainer.innerHTML = '';
    if (reservations.length) {
        reservations.forEach(r => {
            const row = document.querySelector('#template .rowEachReservation').cloneNode(true);
            row.querySelector('.stdName').innerText    = r.name;
            row.querySelector('.stdNo').innerText      = r.studentNo;
            row.querySelector('.docName').innerText    = r.hospResTimeDetailDto.hospDocDto.name;
            row.querySelector('.resDate').innerText    = r.hospResTimeDetailDto.date;
            row.querySelector('.resTime').innerText    = r.hospResTimeDetailDto.time.slice(0,5);
            row.querySelector('.resComment').innerText = r.comment;
            row.querySelector('.reservationCancelBtn').onclick = () => {
                if (confirm('정말 취소하시겠습니까?')) {
                    fetch(`/api/hosp/exrelation/cancelReservation?id=${r.id}`)
                        .then(() => fetchReservationAndChart(studentId, studentName, studentNo));
                }
            };
            resContainer.append(row);
        });
    } else {
        resContainer.innerHTML = `<div class="text-center text-muted py-3">예약 내역이 없습니다</div>`;
    }

    // 진료 기록 렌더
    const chartContainer = document.getElementById('modalChartList');
    chartContainer.innerHTML = '';
    if (charts.length) {
        charts.forEach(c => {
            const row = document.querySelector('#template .rowEachTreat').cloneNode(true);
            row.querySelector('.stdName').innerText    = c.name;
            row.querySelector('.stdNo').innerText      = c.studentNo;
            row.querySelector('.docName').innerText    = c.hospDocDto.name;
            row.querySelector('.resDate').innerText    = c.hospDxDetailDto.createdAt.substr(0,10);
            row.querySelector('.resTime').innerText    = c.hospDxDetailDto.createdAt.substr(11,5);
            row.querySelector('.resComment').innerText = c.comment;
            // 결제 정보
            const receiptDto     = c.hospDxDetailDto.hospReceiptDetailDto;
            const receiptSection = row.querySelector('.receipt-section');
            if (receiptDto && receiptDto.amount != null) {
                receiptSection.classList.remove('d-none');
                row.querySelector('.receiptAmount').innerText = receiptDto.amount.toLocaleString('ko-KR') + '원';
                row.querySelector('.receiptMethod').innerText = receiptDto.hospPaymentDto?.method || '—';
            }
            chartContainer.append(row);
        });
    } else {
        chartContainer.innerHTML = `<div class="text-center text-muted py-3">진료 기록이 없습니다</div>`;
    }
}
