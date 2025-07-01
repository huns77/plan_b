// /hospital/js/exrelation/ExRelReservation.js
// ==== helper: item → 상태 문자열 반환 ====
function getStatus(item) {
    if (!item.enter) return '대기 중';
    if (item.hospDxDetailDto.id === 0) return '진료 중';
    if (item.hospDxDetailDto.hospRxDetailDto?.print === false) return '처방전 대기';
    if (item.hospDxDetailDto.hospReceiptDetailDto.hospPaymentDto.id === 0) return '수납 대기';
    return '수납 완료';
}

// ── 전역 ──
let currentSequenceList = [];
const statusOrder = {
    '대기 중': 0,
    '진료 중': 1,
    '처방전 대기': 2,
    '수납 대기': 3,
    '수납 완료': 4
};
let origPaidCount = 0;
let origPaidAmount = 0;


// 페이지 로드 시
window.addEventListener('DOMContentLoaded', () => {
    initDatePicker();
    bindStatusDropdown();
});

function bindStatusDropdown() {
    document
        .querySelectorAll('#statusDropdownMenu .dropdown-item')
        .forEach(el => {
            el.addEventListener('click', e => {
                e.preventDefault();
                const status = el.dataset.status;
                // 버튼 라벨 교체
                document.getElementById('statusDropdownBtn').innerText = el.innerText;

                // 필터링 & 시간순 정렬
                let filtered = status === 'all'
                    ? currentSequenceList
                    : currentSequenceList.filter(item => getStatus(item) === status);

                filtered = filtered.sort((a,b) => getStatusTime(b) - getStatusTime(a));
                renderPersonalSequence(filtered);
            });
        });
}

// 상태별로 화면에 찍히는 시각을 Date 객체로 반환
function getStatusTime(item) {
    if (!item.enter) {
        // 대기 중: 예약 생성 시각
        return new Date(item.createdAt);
    }
    if (item.hospDxDetailDto.id === 0) {
        // 진료 중: 진료 시작 시각이 따로 없다면 예약 시각 사용
        return new Date(item.createdAt);
    }
    if (item.hospDxDetailDto.hospRxDetailDto?.print === false) {
        // 처방전 대기: 처방전 생성 시각
        return new Date(item.hospDxDetailDto.hospRxDetailDto.createdAt);
    }
    if (item.hospDxDetailDto.hospReceiptDetailDto.hospPaymentDto.id === 0) {
        // 수납 대기: 영수증 생성 시각
        return new Date(item.hospDxDetailDto.hospReceiptDetailDto.createdAt);
    }
    // 수납 완료: 실제 결제 완료 시각
    return new Date(item.hospDxDetailDto.hospReceiptDetailDto.hospPaymentDto.createdAt);
}

// 1) DatePicker 초기화 및 초기 데이터 로드
function initDatePicker() {
    const picker = document.getElementById('datePicker');
    const ptStatusDate      = document.getElementById('ptStatusDate');
    const spanReservationDate  = document.getElementById('spanReservationDate');
    const spanRegisterDate     = document.getElementById('spanRegisterDate');

    // 오늘 날짜 세팅
    const today = new Date();
    picker.value = toInputValue(today);
    const disp = '(' + toDisplayText(today) + ')';
    ptStatusDate.innerText      = disp;
    spanReservationDate.innerText = disp;
    spanRegisterDate.innerText    = disp;

    // 초기 데이터 로드
    personalSequence(picker.value);
    reservationByDate(picker.value);
    registerByDate(picker.value);

    // 날짜 선택 시 다시 로드
    picker.addEventListener('change', function () {
        if (!this.value) return;
        const selected = this.value;
        const display = '(' + toDisplayText(new Date(this.value)) + ')';
        ptStatusDate.innerText      = display;
        spanReservationDate.innerText = display;
        spanRegisterDate.innerText    = display;

        personalSequence(selected);
        reservationByDate(selected);
        registerByDate(selected);
    });
}


// // 2) 개인 순서(대기/진료/수납) 리스트
// function personalSequence(date) {
//     fetch(`/api/hosp/exrelation/personalSequence?date=${date}`)
//         .then(r => r.json())
//         .then(list => {
//             const countEl = document.getElementById('ptStatusCount');
//             countEl.innerText = '총 ' + list.length + '건';
//             const box = document.getElementById('colPersonalSequenceListBox');
//             box.innerHTML = '';
//
//             let paidCount = 0, paidAmount = 0;
//             list.forEach((item, idx) => {
//                 const row = document.querySelector('#template .rowEachPersonalSequence').cloneNode(true);
//                 row.querySelector('.colPersonalName').innerText    = item.name;
//                 row.querySelector('.colPersonalStdNo').innerText   = item.studentNo;
//                 row.querySelector('.colPersonalBirth').innerText   = item.birth;
//                 row.querySelector('.colPersonalComment').innerText = item.comment;
//                 row.querySelector('.colPersonalDoc').innerText     = item.hospDocDto.name;
//
//                 const statusEl = row.querySelector('.spanPersonalStatus');
//                 const timeEl   = row.querySelector('.spanPersonalStatusTime');
//                 if (!item.enter) {
//                     // — 대기중 클릭 시 진료전환 모달
//                     statusEl.innerText = '대기 중 ';
//                     statusEl.style.cursor = 'pointer';
//                     statusEl.onclick = () => {
//                         if (treatingExists) {
//                             alert('이미 진료중인 환자가 있습니다.');
//                         } else {
//                             openTreatModal(item);
//                         }
//                     };
//                     timeEl.innerText = '(' + item.createdAt.substring(11,16) + ')';
//
//                 } else if (item.hospDxDetailDto.id === 0) {
//                     statusEl.innerText = '진료 중';
//                     // 클릭 금지
//
//                 } else if (item.hospDxDetailDto.hospRxDetailDto?.print === false) {
//                     // — 처방전 대기 클릭 시 발급 모달
//                     statusEl.innerText = '처방전 대기 ';
//                     statusEl.style.cursor = 'pointer';
//                     statusEl.onclick = () => renderRx(item);
//                     timeEl.innerText = '(' + item.hospDxDetailDto.hospRxDetailDto.createdAt.substring(11,16) + ')';
//
//                 } else if (item.hospDxDetailDto.hospReceiptDetailDto.hospPaymentDto.id === 0) {
//                     // — 수납 대기 클릭 시 결제
//                     statusEl.innerText = '수납 대기 ';
//                     statusEl.style.cursor = 'pointer';
//                     const receipt = item.hospDxDetailDto.hospReceiptDetailDto;
//                     statusEl.onclick = () => startKakaoPay(receipt.id, receipt.amount, item.name, item.studentNo);
//                     timeEl.innerText = '(' + receipt.createdAt.substring(11,16) + ')';
//
//                 } else {
//                     statusEl.innerText = '수납 완료 ';
//                     paidCount++;
//                     paidAmount += item.hospDxDetailDto.hospReceiptDetailDto.amount;
//                     timeEl.innerText = '(' + item.hospDxDetailDto.hospReceiptDetailDto.hospPaymentDto.createdAt.substring(11, 16) + ')';
//                 }
//
//                 box.appendChild(row);
//                 if (idx < list.length - 1) {
//                     box.appendChild(document.querySelector('#template .rowBorder').cloneNode(true));
//                 }
//             });
//
//             document.getElementById('spanPaymentCompleteCount').innerText     = paidCount + '건';
//             document.getElementById('colPaymentCompleteAmount').innerText   = paidAmount.toLocaleString('ko-KR') + '원';
//
//             if (list.length === 0) {
//                 box.style.textAlign = 'center';
//                 box.innerText       = '해당일의 환자가 없습니다';
//             }
//         });
// }

// ▶ 정렬 방향 토글용 플래그
let statusAsc = true;

// ── personalSequence: 데이터 가져와 렌더 & 클릭 핸들러 부착 ──
function personalSequence(date) {
    fetch(`/api/hosp/exrelation/personalSequence?date=${date}`)
        .then(r => r.json())
        .then(list => {
            // 1) 전체 “수납 완료” 건수·금액 계산 & 글로벌에 저장
            const completed = list.filter(item =>
                // hospPaymentDto.id가 0보다 큰 경우만
                (item.hospDxDetailDto?.hospReceiptDetailDto?.hospPaymentDto?.id || 0) > 0
            );
            origPaidCount  = completed.length;
            origPaidAmount = completed.reduce((sum, it) =>
                    sum + (it.hospDxDetailDto?.hospReceiptDetailDto?.amount || 0)
                , 0);

            // 2) 상단 카드 업데이트 (전체 기준)
            document.getElementById('spanPaymentCompleteCount').innerText =
                `${origPaidCount}건`;
            document.getElementById('colPaymentCompleteAmount').innerText =
                `${origPaidAmount.toLocaleString('ko-KR')}원`;

            // 3) 기본 시간순 정렬 후 렌더
            currentSequenceList = [...list].sort((a, b) =>
                getStatusTime(b) - getStatusTime(a)
            );
            renderPersonalSequence(currentSequenceList);
        });
}


// ── 렌더 후, 헤더 클릭 이벤트 한 번만 등록 ──
window.addEventListener('DOMContentLoaded', () => {
    initDatePicker();

    const header = document.getElementById('statusHeader');
    if (header) {
        header.addEventListener('click', () => {
            // 상태 기준으로 정렬
            const sorted = [...currentSequenceList].sort((a,b) => {
                function getStatus(item) {
                    if (!item.enter)                            return '대기 중';
                    if (item.hospDxDetailDto.id === 0)          return '진료 중';
                    if (item.hospDxDetailDto.hospRxDetailDto?.print === false) return '처방전 대기';
                    if (item.hospDxDetailDto.hospReceiptDetailDto.hospPaymentDto.id === 0) return '수납 대기';
                    return '수납 완료';
                }
                const sa = statusOrder[getStatus(a)];
                const sb = statusOrder[getStatus(b)];
                return statusAsc ? sa - sb : sb - sa;
            });
            statusAsc = !statusAsc;              // 다음 클릭 때 반대로
            renderPersonalSequence(sorted);
        });
    }
});


// ── 실제 렌더링 로직을 분리 ──
function renderPersonalSequence(list) {
    document.getElementById('ptStatusCount').innerText = `총 ${list.length}건`;

    const box = document.getElementById('colPersonalSequenceListBox');
    box.innerHTML = '';

    list.forEach((item, idx) => {
        const row = document.querySelector('#template .rowEachPersonalSequence')
            .cloneNode(true);
        row.querySelector('.colPersonalName').innerText    = item.name;
        row.querySelector('.colPersonalStdNo').innerText   = item.studentNo;
        row.querySelector('.colPersonalBirth').innerText   = item.birth;
        row.querySelector('.badgeWaitingEr').innerText     = item.er ? '응급' : '';
        row.querySelector('.colPersonalComment').innerText = item.comment;
        row.querySelector('.colPersonalDoc').innerText     = item.hospDocDto.name;

        const statusEl = row.querySelector('.spanPersonalStatus');
        const timeEl   = row.querySelector('.spanPersonalStatusTime');
        if (!item.enter) {
            statusEl.innerText = '대기 중 ';
            statusEl.style.cursor = 'pointer';
            statusEl.onclick = () => openTreatModal(item);
            timeEl.innerText = '(' + item.createdAt.substring(11,16) + ')';

        } else if (item.hospDxDetailDto.id === 0) {
            statusEl.innerText = '진료 중';

        } else if (item.hospDxDetailDto.hospRxDetailDto?.print === false) {
            statusEl.innerText = '처방전 대기 ';
            statusEl.style.cursor = 'pointer';
            statusEl.onclick = () => renderRx(item);
            timeEl.innerText = '(' + item.hospDxDetailDto.hospRxDetailDto.createdAt.substring(11,16) + ')';

        } else if (item.hospDxDetailDto.hospReceiptDetailDto.hospPaymentDto.id === 0) {
            statusEl.innerText = '수납 대기 ';
            statusEl.style.cursor = 'pointer';
            const receipt = item.hospDxDetailDto.hospReceiptDetailDto;
            statusEl.onclick = () => startKakaoPay(receipt.id, receipt.amount, item.name, item.studentNo);
            timeEl.innerText = '(' + receipt.createdAt.substring(11,16) + ')';

        } else {
            statusEl.innerText = '수납 완료 ';
            // paidCount++;
            // paidAmount += item.hospDxDetailDto.hospReceiptDetailDto.amount;
            timeEl.innerText = '(' + item.hospDxDetailDto.hospReceiptDetailDto.hospPaymentDto.createdAt.substring(11, 16) + ')';
        }

        box.appendChild(row);
        if (idx < list.length - 1) {
            box.appendChild(document.querySelector('#template .rowBorder').cloneNode(true));
        }
    });

    if (list.length === 0) {
        box.style.textAlign = 'center';
        box.innerText = '해당일의 환자가 없습니다';
    }
}

//d
// 전역 키
const RECENTLY_RECEIVED_KEY = 'recentlyReceived';
// sessionStorage 에 저장된 예약 ID 배열
let recentlyReceived = JSON.parse(sessionStorage.getItem(RECENTLY_RECEIVED_KEY) || '[]');

// ── 예약 리스트 렌더링 ──
function reservationByDate(date) {
    // 최신화
    recentlyReceived = JSON.parse(sessionStorage.getItem(RECENTLY_RECEIVED_KEY) || '[]');
    const receivedSet = new Set(recentlyReceived);

    fetch(`/api/hosp/exrelation/reservationList?date=${date}`)
        .then(r => r.json())
        .then(list => {
            const box = document.getElementById('colReservationDateListBox');
            box.innerHTML = '';

            list.forEach((resv, idx) => {
                const row = document.querySelector('#template .rowEachReservation').cloneNode(true);
                // ▶ DOM 에 예약 고유 ID 저장
                row.dataset.reservationId = resv.id;

                // 데이터 세팅
                row.querySelector('.spanReservationName').innerText   = resv.name;
                row.querySelector('.spanReservationStdNo').innerText  = `(${resv.studentNo})`;
                row.querySelector('.colReservationTime').innerText    = resv.hospResTimeDetailDto.time.substring(0,5);
                row.querySelector('.colReservationDoc').innerText     = resv.hospResTimeDetailDto.hospDocDto.name;
                row.querySelector('.colReservationComment').innerText = resv.comment;

                const btn = row.querySelector('.receiveBtn');
                if (receivedSet.has(resv.id)) {
                    // 이미 접수된 경우
                    btn.remove();
                    ['.spanReservationName', '.spanReservationStdNo',
                        '.colReservationTime', '.colReservationDoc',
                        '.colReservationComment']
                        .forEach(sel => row.querySelector(sel).classList.add('text-secondary'));

                } else {
                    // 미접수: 모달 연결
                    btn.onclick = () => openReceiveModal(resv, row);
                }

                box.appendChild(row);
                if (idx < list.length - 1) {
                    box.appendChild(document.querySelector('#template .rowBorder').cloneNode(true));
                }
            });

            if (list.length === 0) {
                box.style.textAlign = 'center';
                box.innerText = '해당일의 예약자가 없습니다';
            }
            // 통계
            document.getElementById('spanReservationCountDate').innerText  = `${list.length}건`;
            document.getElementById('spanTotalReservationCount').innerText = list.length;
        });
}


// 4) 당일 방문자 리스트
function registerByDate(date) {
    fetch(`/api/hosp/exrelation/registerList?date=${date}`)
        .then(r => r.json())
        .then(list => {
            document.getElementById('spanTotalRegisterCount').innerText = list.length;
            document.getElementById('spanRegisterCountDate').innerText  = list.length + '건';

            const box = document.getElementById('colRegisterListBox');
            box.innerHTML = '';

            list.forEach((item, idx) => {
                const row = document.querySelector('#template .rowEachRegister').cloneNode(true);
                row.querySelector('.registerName').innerText       = item.name;
                row.querySelector('.registerStdNo').innerText      = '(' + item.studentNo + ')';
                row.querySelector('.colRegisterTime').innerText    = item.createdAt.substring(11,16);
                row.querySelector('.colRegisterDoc').innerText     = item.hospDocDto.name;
                row.querySelector('.colRegisterComment').innerText = item.comment;

                box.appendChild(row);
                if (idx < list.length - 1) {
                    box.appendChild(document.querySelector('#template .rowBorder').cloneNode(true));
                }
            });

            if (list.length === 0) {
                box.style.textAlign = 'center';
                box.innerText       = '해당일의 접수자가 없습니다';
            }
        });
}

// 5) 예약 취소
function cancelReservation(id) {
    fetch(`/api/hosp/std/cancelReservation?id=${id}`)
        .then(r => r.json())
        .then(() => {
            const date = document.getElementById('datePicker').value;
            reservationByDate(date);
        });
}

// ── 접수 모달 열기 & 처리 ──
function openReceiveModal(reservation, row) {
    // 모달 초기화
    document.getElementById('recvName').innerText     = reservation.name;
    document.getElementById('recvStdNo').innerText    = reservation.studentNo;
    document.getElementById('recvDateTime').innerText =
        `${reservation.hospResTimeDetailDto.date} ${reservation.hospResTimeDetailDto.time.substring(0,5)}`;
    document.getElementById('inputTemp').value       = '';
    document.getElementById('inputEmergency').checked = false;

    // 버튼 교체 후 핸들러 등록
    const oldBtn = document.getElementById('btnReceiveConfirm');
    const newBtn = oldBtn.cloneNode(true);
    oldBtn.replaceWith(newBtn);

    newBtn.addEventListener('click', async () => {
        const temp = parseFloat(document.getElementById('inputTemp').value);
        if (isNaN(temp)) {
            alert('정확한 체온을 입력해주세요.');
            return;
        }
        const isEmergency = document.getElementById('inputEmergency').checked;

        const payload = {
            stdId: reservation.stdId,
            temp,
            isEr: isEmergency,
            comment: reservation.comment,
            docId: reservation.hospResTimeDetailDto.docId
        };

        try {
            const resp = await fetch('/api/hosp/exrelation/reservationPtComing', {
                method:  'POST',
                headers: {'Content-Type':'application/json'},
                body:    JSON.stringify(payload)
            });
            if (!resp.ok) throw new Error(resp.status);

            alert('접수가 완료되었습니다.');
            bootstrap.Modal.getInstance(document.getElementById('modalReceive')).hide();

            // ▶ sessionStorage 에 예약 ID 추가
            recentlyReceived.push(reservation.id);
            sessionStorage.setItem(RECENTLY_RECEIVED_KEY, JSON.stringify(recentlyReceived));

            // ▶ 해당 row만 버튼 제거 & 회색 텍스트
            const btn = row.querySelector('.receiveBtn');
            if (btn) btn.remove();
            ['.spanReservationName', '.spanReservationStdNo',
                '.colReservationTime', '.colReservationDoc',
                '.colReservationComment']
                .forEach(sel => {
                    const el = row.querySelector(sel);
                    if (el) el.classList.add('text-secondary');
                });

        } catch (e) {
            console.error(e);
            alert('접수 처리 중 오류가 발생했습니다.');
        }
    });

    bootstrap.Modal.getOrCreateInstance(document.getElementById('modalReceive')).show();
}

// ────────── 유틸리티 ──────────
function toInputValue(date) {
    const yy = date.getFullYear();
    const mm = String(date.getMonth()+1).padStart(2,'0');
    const dd = String(date.getDate()).padStart(2,'0');
    return `${yy}-${mm}-${dd}`;
}
function toDisplayText(date) {
    return `${date.getFullYear()}년 ${date.getMonth()+1}월 ${date.getDate()}일`;
}

// ❷ 결제 준비 시작 함수
async function startKakaoPay(receiptId, amount, name, studentNo) {
    const formatted = amount.toLocaleString('ko-KR');
    if (!confirm(`${name}(${studentNo})님, ${formatted}원 결제하시겠습니까?`)) return;
    sessionStorage.setItem('returnUrl', window.location.pathname);
    const res = await fetch('/hosp/exrelation/kakaoPay', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ receiptId, amount })
    });
    if (!res.ok) { alert('결제 준비 실패'); return; }
    const { url } = await res.json();
    window.location.href = url;
}

// ❼ 진료전환 모달 열기
let _currentPatientToTreat = null;
function openTreatModal(pat) {
    _currentPatientToTreat = pat;
    const modalEl = document.getElementById('modalForTreat');
    const modal   = bootstrap.Modal.getOrCreateInstance(modalEl);
    modal.show();
    // 버튼 클릭 핸들러
    modalEl.querySelector('#treatConfirm').onclick = () => {
        fetch(`/api/hosp/exrelation/enteringPt?ptId=${pat.id}`)
            .then(r => r.json())
            .then(() => {
                alert('진료중으로 변경되었습니다.');
                modal.hide();
                // 예약 페이지용 다시 조회
                const date = document.getElementById('datePicker').value;
                personalSequence(date);
            });
    };
}

// ❽ 처방전 발급 모달
function renderRx(info) {
    const modalEl = document.getElementById('modalForHome');
    const modal   = bootstrap.Modal.getOrCreateInstance(modalEl);
    modalEl.querySelector('#modalForHomeLabel')
        .textContent = `${info.name}(${info.studentNo}) 처방전 발행`;
    // 바디
    const bodyBox = modalEl.querySelector('#modalBodyBox');
    bodyBox.innerHTML = `<p>처방전을 발급하시겠습니까?</p>`;
    // 버튼
    modalEl.querySelector('#submitRegister').onclick = () => {
        fetch('/api/hosp/exrelation/printRx', {
            method:  'PATCH',
            headers: {'Content-Type':'application/json'},
            body:    JSON.stringify({ dxId: info.hospDxDetailDto.id })
        })
            .then(r => r.json())
            .then(() => {
                alert('처방전 발급 완료');
                modal.hide();
                const date = document.getElementById('datePicker').value;
                personalSequence(date);
            });
    };
    modal.show();
}