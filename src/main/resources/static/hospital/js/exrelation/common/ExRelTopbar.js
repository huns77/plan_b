// ExRelTopbar.js

window.addEventListener("DOMContentLoaded", () => {
    registerBtnAction();
    registerModalSubmitAction();
    modalReset();
    initStudentSearch();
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
        if (list.length <= pageSize) return;  // threshold

        const ul = document.createElement('ul');
        ul.className = 'pagination justify-content-center';

        // ◀ 이전
        ul.append(createPageItem('‹', currentPage > 1, () => renderPage(currentPage - 1)));
        // 번호
        for (let i = 1; i <= totalPages(); i++) {
            ul.append(createPageItem(i, true, () => renderPage(i), i === currentPage));
        }
        // 다음 ▶
        ul.append(createPageItem('›', currentPage < totalPages(), () => renderPage(currentPage + 1)));

        pageContainer.appendChild(ul);
    }

    function createPageItem(label, enabled, onClick, active = false) {
        const li = document.createElement('li');
        li.className = 'page-item' + (enabled ? '' : ' disabled') + (active ? ' active' : '');
        const a = document.createElement('a');
        a.className = 'page-link';
        a.href = '#';
        a.innerHTML = label;
        if (enabled) a.addEventListener('click', e => { e.preventDefault(); onClick(); });
        li.appendChild(a);
        return li;
    }

    renderPage(1);
}

// ───────── 모달 전용 렌더러 ─────────
function renderModalReservationRow(r, container) {
    const row = document.querySelector('#template .rowEachReservation').cloneNode(true);
    row.querySelector('.stdName').innerText    = r.name;
    row.querySelector('.stdNo').innerText      = r.studentNo;
    row.querySelector('.docName').innerText    = r.hospResTimeDetailDto.hospDocDto?.name || '–';
    row.querySelector('.resDate').innerText    = r.hospResTimeDetailDto.date;
    row.querySelector('.resTime').innerText    = r.hospResTimeDetailDto.time.slice(0,5);
    row.querySelector('.resComment').innerText = r.comment;
    row.querySelector('.reservationCancelBtn')
        .onclick = () => {
        if (confirm('정말 취소하시겠습니까?')) {
            fetch(`/api/hosp/exrelation/cancelReservation?id=${r.id}`)
                .then(() => fetchReservationAndChart(currentStudentId, currentStudentName, currentStudentNo));
        }
    };
    container.appendChild(row);
}

function renderModalChartRow(c, container) {
    const row = document.querySelector('#template .rowEachTreat').cloneNode(true);
    row.querySelector('.stdName').innerText    = c.name;
    row.querySelector('.stdNo').innerText      = c.studentNo;
    row.querySelector('.docName').innerText    = c.hospDocDto.name;
    row.querySelector('.resDate').innerText    = c.hospDxDetailDto.createdAt.substr(0,10);
    row.querySelector('.resTime').innerText    = c.hospDxDetailDto.createdAt.substr(11,5);
    row.querySelector('.resComment').innerText = c.comment;
    const receipt = c.hospDxDetailDto.hospReceiptDetailDto;
    if (receipt?.amount != null) {
        const sec = row.querySelector('.receipt-section');
        sec.classList.remove('d-none');
        row.querySelector('.receiptAmount').innerText = receipt.amount.toLocaleString() + '원';
        row.querySelector('.receiptMethod').innerText = receipt.hospPaymentDto?.method || '–';
    }
    container.appendChild(row);
}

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
            if (el.tagName === 'SELECT') {
                el.selectedIndex = 0;
            } else if (el.type === 'checkbox') {
                el.checked = false;
            } else {
                el.value = '';
            }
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
    // 변경: .value → .checked
    const patientIsEr    = document.getElementById('patientIsEr').checked;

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


    // 모달 타이틀 설정
    document.getElementById('modalStudentInfoLabel')
        .innerText = `${studentName} (${studentNo})`;

    const [reservations, charts] = await Promise.all([
        fetch(`/api/hosp/exrelation/reservationCheck?id=${studentId}`).then(r => r.json()),
        fetch(`/api/hosp/exrelation/studentChart?id=${studentId}`).then(r => r.json())
    ]);

    // 예약 리스트 페이징 (3개씩, 4개부터)
    const resContainer = document.getElementById('modalReservationList');
    const resNav       = document.getElementById('modalReservationPagination');
    setupBootstrapPagination(
        reservations,
        2,
        resContainer,
        resNav,
        renderModalReservationRow
    );

    // 진료 기록 페이징 (5개씩, 6개부터)
    const chartContainer = document.getElementById('modalChartList');
    const chartNav       = document.getElementById('modalChartPagination');
    setupBootstrapPagination(
        charts,
        3,
        chartContainer,
        chartNav,
        renderModalChartRow
    );
}
