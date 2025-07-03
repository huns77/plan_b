// ExRelHome.js

// ——————————————————————————————————————————————
// ❶ 결제 상태 알림 & URL 쿼리 지우기
// ——————————————————————————————————————————————
document.addEventListener("DOMContentLoaded", () => {
    const params = new URLSearchParams(window.location.search);
    const status = params.get('paymentStatus'); // 'success' | 'cancel' | 'fail'
    if (status === 'cancel') {
        alert("결제가 취소되었습니다.");
    } else if (status === 'fail') {
        alert("결제에 실패했습니다. 다시 시도해주세요.");
    } else if (status === 'success') {
        alert("결제가 완료되었습니다. 감사합니다.");
    }
    if (status) {
        window.history.replaceState({}, "", window.location.pathname);
    }
});

// ——————————————————————————————————————————————
// ❷ 결제 준비 시작 함수
// ——————————————————————————————————————————————
async function startKakaoPay(receiptId, amount, name, studentNo) {
    const formatted = amount.toLocaleString('ko-KR');
    if (!confirm(`${name}(${studentNo})님, ${formatted}원 결제하시겠습니까?`)) {
        return;
    }
    sessionStorage.setItem('returnUrl', window.location.pathname);

    // POST 요청으로 body 에 JSON 담아서 보냅니다.
    const res = await fetch('/hosp/exrelation/kakaoPay', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ receiptId, amount })
    });
    if (!res.ok) {
        alert('결제 준비 요청에 실패했습니다.');
        return;
    }
    const { url } = await res.json();
    // 카카오페이로 리다이렉트
    window.location.href = url;
}

// ——————————————————————————————————————————————
// ❸ 화면 초기화 & 주기적 갱신
// ——————————————————————————————————————————————
window.addEventListener("DOMContentLoaded", () => {
    renderWaitingList();
    setInterval(renderWaitingList, 3000);
    renderToday();
    reservationToday();
    registerToday();
    personalSequenceToday();
});

// ——————————————————————————————————————————————
// 방문·예약·처방·수납·완료 통계
// ——————————————————————————————————————————————
const registerToday = () => {
    fetch(`/api/hosp/exrelation/registerList`)
        .then(r => r.json())
        .then(list => {
            document.getElementById('spanTotalRegisterCount').innerText = list.length;
        });
};
const reservationToday = () => {
    fetch(`/api/hosp/exrelation/reservationList`)
        .then(r => r.json())
        .then(list => {
            document.getElementById('spanTotalReservationCount').innerText = list.length;
        });
};

// ——————————————————————————————————————————————
// ❹ 처방·수납·완료 현황
// ——————————————————————————————————————————————
const personalSequenceToday = () => {
    fetch(`/api/hosp/exrelation/personalSequence`)
        .then(r => r.json())
        .then(list => {
            // 처방전 대기
            const rxWait = list.filter(i =>
                i.hospDxDetailDto?.hospRxDetailDto != null &&
                i.hospDxDetailDto.hospRxDetailDto.print === false
            );
            const rxBox = document.getElementById('colRxWaitListBox');
            rxBox.innerHTML = '';
            document.getElementById('colRxWaitCount').innerText = rxWait.length;
            document.getElementById('rxCountSpan').innerText = ' - ' + rxWait.length + '명';
            rxWait.forEach((info, idx) => {
                const row = document.querySelector('#template .rowEachRxWaiting').cloneNode(true);
                row.querySelector('.rxWaitingName').innerText = info.name;
                row.querySelector('.rxWaitingStdNo').innerText = `(${info.studentNo})`;
                row.querySelector('.spanRxWaitingTime').innerText = info.hospDxDetailDto.hospRxDetailDto.createdAt.substring(11, 16);
                row.querySelector('.colRxWaitingNamespace').onclick = () => renderRx(info);
                row.querySelector('.rxPrinting').innerText = '발급';
                row.querySelector('.rxPrinting').onclick = () => renderRx(info);
                rxBox.appendChild(row);
                if (idx < rxWait.length - 1) {
                    rxBox.appendChild(document.querySelector('#template .rowBorderBottomLine').cloneNode(true));
                }
            });
            if (rxWait.length === 0) {
                rxBox.style.textAlign = 'center';
                rxBox.innerText = "처방전 발급 대기 중인 환자가 없습니다";
            }

            // 수납 대기
            const receiptWait = list.filter(i =>
                i.hospDxDetailDto?.hospRxDetailDto?.print &&
                !i.hospDxDetailDto.hospReceiptDetailDto.hospPaymentDto.createdAt
            );
            const colReceiptWaitCount = document.getElementById('colReceiptWaitCount');
            colReceiptWaitCount.innerHTML = '';
            colReceiptWaitCount.innerText = receiptWait.length ;
            document.getElementById('receiptCountSpan').innerText = ' - ' + receiptWait.length + '명';

            const payBox = document.getElementById('colReceiptWaitingListBox');
            payBox.innerHTML = '';
            receiptWait.forEach((info, idx) => {
                const row = document.querySelector('#template .rowEachReceiptWaiting').cloneNode(true);
                const nameEl   = row.querySelector('.receiptWaitingName');
                const stdNoEl  = row.querySelector('.receiptWaitingStdNo');
                const timeEl = row.querySelector('.spanReceiptWaitingTime');
                const amountEl = row.querySelector('.receiptWaitingAmount');
                const name      = info.name;
                const stdNo     = info.studentNo;
                const time = info.hospDxDetailDto.hospReceiptDetailDto.createdAt;
                const amount    = info.hospDxDetailDto.hospReceiptDetailDto.amount;
                const receiptId = info.hospDxDetailDto.hospReceiptDetailDto.id;
                nameEl.innerText   = name;
                stdNoEl.innerText  = `(${stdNo})`;
                timeEl.innerText     = time.substring(11, 16);
                amountEl.innerText = amount.toLocaleString('ko-KR') + '원';
                [nameEl, stdNoEl, amountEl, timeEl].forEach(el =>
                    el.addEventListener('click', () =>
                        startKakaoPay(receiptId, amount, name, stdNo, time)
                    )
                );
                payBox.appendChild(row);
                if (idx < receiptWait.length - 1) {
                    payBox.appendChild(document.querySelector('#template .rowBorderBottomLine').cloneNode(true));
                }
            });
            if (receiptWait.length === 0) {
                payBox.style.textAlign = 'center';
                payBox.innerText = "수납 대기 중인 환자가 없습니다";
            }

            // 수납 완료
            const paid = list.filter(i =>
                i.hospDxDetailDto?.hospReceiptDetailDto?.hospPaymentDto?.id
            );
            // document.getElementById('spanPayedCount').innerText = `(${paid.length}건)`;
            const sum = paid.reduce((s,i) => s + i.hospDxDetailDto.hospReceiptDetailDto.amount, 0);
            document.getElementById('totalPaymentPrice').innerText = sum.toLocaleString('ko-KR') + '원 - ' + ` ${paid.length}건`;
        });
};

// ——————————————————————————————————————————————
// ❺ 오늘 날짜 표시
// ——————————————————————————————————————————————
const renderToday = () => {
    const d = new Date();
    const text = `${d.getFullYear()}년 ${d.getMonth()+1}월 ${d.getDate()}일`;

    // 1) getElementsByClassName 사용 시
    // const els = document.getElementsByClassName('localDateTime');
    // for (let i = 0; i < els.length; i++) {
    //     els[i].innerText = text;
    // }

    // 또는 2) querySelectorAll + forEach 사용
    document.querySelectorAll('.localDateTime').forEach(el => el.innerText = text);
};



// ——————————————————————————————————————————————
// ❻ 진료 대기 목록
// ——————————————————————————————————————————————
const renderWaitingList = () => {
    fetch(`/api/hosp/exrelation/waitingAndTreatPTList`)
        .then(r => r.json())
        .then(json => {
            const entered = json.find(i => i.enter);
            document.getElementById('treatingStdName').innerText =
                entered
                    ? `${entered.name}(${entered.studentNo}) 진료 중`
                    : '진료중인 환자 없음';

            const list = json.filter(i => !i.enter && !i.cancel);
            const box = document.getElementById('colWaitingListBox');
            box.innerHTML = '';
            document.getElementById('colWaitingCount').innerText = list.length;
            document.getElementById('waitingCountSpan').innerText = ' - ' + list.length + '명';
            list.forEach((p, idx) => {
                const row = document.querySelector('#template .rowEachWaiting').cloneNode(true);
                row.querySelector('.spanWaitingStdName').innerText = p.name;
                row.querySelector('.spanWaitingStdNo').innerText   = `(${p.studentNo}) - `;
                row.querySelector('.spanWaitingTime').innerText    = p.createdAt.substring(11,16);
                row.querySelector('.badgeWaitingEr').innerText     = p.er ? '응급' : '';
                row.querySelector('.waitingStdDoc').innerText      = p.hospDocDto.name;
                row.querySelector('.colWaitingNameStdNo').onclick = () => openTreatModal(p);
                box.appendChild(row);
                if (idx < list.length - 1) {
                    box.appendChild(document.querySelector('#template .rowBorderBottomLine').cloneNode(true));
                }
            });
            if (list.length === 0) {
                box.style.textAlign = 'center';
                box.innerText = '대기자가 없습니다';
            }
        });
};

// ——————————————————————————————————————————————
// ❼ 진료중 전환 모달
// ——————————————————————————————————————————————
let _currentPatientToTreat = null;
const openTreatModal = p => {
    _currentPatientToTreat = p;
    const modalEl = document.getElementById('modalForTreat');
    const modal = bootstrap.Modal.getOrCreateInstance(modalEl);
    modal.show();
    const btn = modalEl.querySelector('#treatConfirm');
    btn.onclick = () => {
        fetch(`/api/hosp/exrelation/enteringPt?ptId=${_currentPatientToTreat.id}`)
            .then(r => r.json())
            .then(() => {
                alert('진료중으로 변경되었습니다.');
                modal.hide();
                renderWaitingList();
            });
    };
};

// ——————————————————————————————————————————————
// ❽ 처방전 발급 모달 (renderRx / printRx)
// ——————————————————————————————————————————————

/**
 * renderRx(info)
 *  - info: personalSequenceToday() 로 받아온 환자 정보 객체
 *  - 처방전 발급 확인 모달을 띄우고, “발급” 클릭 시 printRx() 호출
 */
function renderRx(info) {
    // 1) 모달 엘리먼트 & 인스턴스
    const modalEl = document.getElementById('modalForHome');
    const modal   = bootstrap.Modal.getOrCreateInstance(modalEl);

    // 2) 제목 셋업
    modalEl.querySelector('#modalForHomeLabel')
        .textContent = `${info.name}(${info.studentNo}) 처방전 발행`;

    // 3) 바디 셋업
    const bodyBox   = modalEl.querySelector('#modalBodyBox');
    bodyBox.innerHTML = '';
    const templateRx = document.querySelector('#template .rowEachRx').cloneNode(true);
    templateRx.querySelector('.modalStdName').innerText  = info.name;
    templateRx.querySelector('.modalStdNo').innerText  = info.studentNo;
    templateRx.querySelector('.modalGender').innerText = info.gender === 'M' ? '남' : '여';
    bodyBox.appendChild(templateRx);

    // 4) 푸터 메시지
    const footerBox  = modalEl.querySelector('#colModalHomeFooterBox');
    footerBox.innerHTML = '';
    const footerRow  = document.querySelector('#template .rowEachModalHomeFooter').cloneNode(true);
    footerRow.querySelector('.colModalHomeFooterText').innerText =
        "처방전을 발급하시겠습니까?";
    footerBox.appendChild(footerRow);

    // 5) 확인 버튼 클론 → 이벤트 바인딩
    const oldBtn = modalEl.querySelector('#submitRegister');
    const newBtn = oldBtn.cloneNode(true);
    oldBtn.replaceWith(newBtn);
    newBtn.addEventListener('click', () => printRx(info));

    // 6) 모달 띄우기
    modal.show();
}
/**
 * printRx(info)
 *  - info: renderRx() 로 전달된 동일한 환자 객체
 *  - 서버에 PATCH 요청하여 처방전 발급 상태를 갱신한 뒤 모달 닫고 목록 갱신
 */
function printRx(info) {
    const payload = { dxId: info.hospDxDetailDto.id };
    fetch(`/api/hosp/exrelation/printRx`, {
        method: 'PATCH',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
    })
        .then(res => {
            if (!res.ok) throw new Error(`HTTP ${res.status}`);
            return res.json();
        })
        .then(() => {
            alert('처방전이 발급되었습니다.');
            const modalEl = document.getElementById('modalForHome');
            bootstrap.Modal.getInstance(modalEl).hide();
            personalSequenceToday();  // 발급 대기 / 완료 현황 갱신
        })
        .catch(err => {
            console.error(err);
            alert('처방전 발급 중 오류가 발생했습니다.');
        });
}
