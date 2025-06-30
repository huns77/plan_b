// // DOMContentLoaded 시 initDatePicker 실행
// window.addEventListener('DOMContentLoaded', function () {
//     initDatePicker();
// });
//
// const registerByDate = function (date) {
//     fetch(`/api/hosp/exrelation/registerList?date=${date}`)
//         .then(response => response.json())
//         .then(list => {
//             console.log(list);
//
//             const colRegisterListBox = document.getElementById("colRegisterListBox");
//             colRegisterListBox.innerHTML = '';
//
//             const spanTotalRegisterCount = document.getElementById('spanTotalRegisterCount');
//             spanTotalRegisterCount.innerText = list.length;
//
//             const spanRegisterCountDate = document.getElementById('spanRegisterCountDate');
//             spanRegisterCountDate.innerText = list.length + '건';
//
//             if (list.length > 0) {
//                 const listCount = list.length;
//                 let count = 1;
//
//                 for (let register of list) {
//                     const rowEachRegister = document.querySelector("#template .rowEachRegister").cloneNode(true);
//
//                     const registerName = rowEachRegister.querySelector('.registerName');
//                     registerName.innerText = register['name'];
//
//                     const registerStdNo = rowEachRegister.querySelector('.registerStdNo');
//                     registerStdNo.innerText = '(' + register['studentNo'] + ')';
//
//                     const colRegisterTime = rowEachRegister.querySelector('.colRegisterTime');
//                     colRegisterTime.innerText = register['createdAt'].substring(11, 16);
//
//                     const colRegisterDoc = rowEachRegister.querySelector('.colRegisterDoc');
//                     colRegisterDoc.innerText = register['hospDocDto']['name'];
//
//                     const colRegisterComment = rowEachRegister.querySelector('.colRegisterComment');
//                     colRegisterComment.innerText = register['comment'];
//
//                     colRegisterListBox.appendChild(rowEachRegister);
//
//                     if (count < listCount) {
//                         // console.log(count + '-' + listCount);
//                         const rowBorder = document.querySelector('#template .rowBorder').cloneNode(true);
//                         colRegisterListBox.appendChild(rowBorder);
//                         count++;
//                     }
//                 }
//
//             } else {
//                 colRegisterListBox.style.textAlign = 'center';
//                 colRegisterListBox.innerText = "해당일의 접수자가 없습니다";
//             }
//
//         });
// };
//
// const reservationByDate = function (date) {
//     fetch(`/api/hosp/exrelation/reservationList?date=${date}`)
//         .then(response => response.json())
//         .then(list => {
//             // console.log(list);
//
//             const spanReservationCountDate = document.getElementById('spanReservationCountDate');
//             spanReservationCountDate.innerText = list.length + '건';
//
//             const spanTotalReservationCount = document.getElementById('spanTotalReservationCount');
//             spanTotalReservationCount.innerText = list.length;
//
//             const colReservationDateListBox = document.getElementById('colReservationDateListBox');
//             colReservationDateListBox.innerHTML = '';
//
//             if (list.length > 0) {
//                 const listCount = list.length;
//                 let count = 1;
//
//                 for (let reservation of list) {
//
//                     const rowEachReservation = document.querySelector('#template .rowEachReservation').cloneNode(true);
//
//                     const spanReservationName = rowEachReservation.querySelector('.spanReservationName');
//                     spanReservationName.innerText = reservation['name'];
//
//                     const spanReservationStdNo = rowEachReservation.querySelector('.spanReservationStdNo');
//                     spanReservationStdNo.innerText = '(' + reservation['studentNo'] + ')';
//
//                     const colReservationTime = rowEachReservation.querySelector('.colReservationTime');
//                     colReservationTime.innerText = reservation['hospResTimeDetailDto']['time'].substring(0, 5);
//
//                     const colReservationDoc = rowEachReservation.querySelector('.colReservationDoc');
//                     colReservationDoc.innerText = reservation['hospResTimeDetailDto']['hospDocDto']['name'];
//
//                     const colReservationComment = rowEachReservation.querySelector('.colReservationComment');
//                     colReservationComment.innerText = reservation['comment'];
//
//                     colReservationDateListBox.appendChild(rowEachReservation);
//
//                     if (count < listCount) {
//                         // console.log(count + '-' + listCount);
//                         const rowBorder = document.querySelector('#template .rowBorder').cloneNode(true);
//                         colReservationDateListBox.appendChild(rowBorder);
//                         count++;
//                     }
//                 }
//             } else {
//                 colReservationDateListBox.style.textAlign = 'center';
//                 colReservationDateListBox.innerText = "해당일의 예약자가 없습니다";
//             }
//         });
//
// };
//
// const personalSequence = function (date) {
//     fetch(`/api/hosp/exrelation/personalSequence?date=${date}`)
//         .then(response => response.json())
//         .then(list => {
//
//             const ptStatusCount = document.getElementById('ptStatusCount');
//             ptStatusCount.innerText = '총 ' + list.length + '건';
//
//             const colPersonalSequenceListBox = document.getElementById('colPersonalSequenceListBox');
//             colPersonalSequenceListBox.innerHTML = '';
//
//
//             if (list.length > 0) {
//                 const listCount = list.length;
//                 let count = 1;
//
//                 let paymentCompleteCount = 0;
//                 let paymentCompleteAmount = 0;
//
//
//                 for (let personalSequence of list) {
//
//                     const rowEachPersonalSequence = document.querySelector('#template .rowEachPersonalSequence').cloneNode(true);
//
//                     const colPersonalName = rowEachPersonalSequence.querySelector('.colPersonalName');
//                     colPersonalName.innerText = personalSequence['name'];
//
//                     const colPersonalStdNo = rowEachPersonalSequence.querySelector('.colPersonalStdNo');
//                     colPersonalStdNo.innerText = personalSequence['studentNo'];
//
//                     const colPersonalBirth = rowEachPersonalSequence.querySelector('.colPersonalBirth');
//                     colPersonalBirth.innerText = personalSequence['birth'];
//
//                     const colPersonalComment = rowEachPersonalSequence.querySelector('.colPersonalComment');
//                     colPersonalComment.innerText = personalSequence['comment'];
//
//                     const colPersonalDoc = rowEachPersonalSequence.querySelector('.colPersonalDoc');
//                     colPersonalDoc.innerText = personalSequence['hospDocDto']['name'];
//
//                     const spanPersonalStatus = rowEachPersonalSequence.querySelector('.spanPersonalStatus');
//                     const spanPersonalStatusTime = rowEachPersonalSequence.querySelector('.spanPersonalStatusTime');
//                     if (personalSequence['enter'] === false) {
//                         spanPersonalStatus.innerText = '대기 중 ';
//                         spanPersonalStatusTime.innerText = '(' + personalSequence['createdAt'].substring(11, 16) + ')';
//                     } else if (personalSequence['hospDxDetailDto']['id'] === 0) {
//                         spanPersonalStatus.innerText = '진료 중 ';
//                         // spanPersonalStatusTime.innerText = '(' + personalSequence['createdAt'] + ')';
//                     } else if (personalSequence['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto']['id']=== 0) {
//                         spanPersonalStatus.innerText = '수납 대기 ';
//                         spanPersonalStatusTime.innerText = '(' + personalSequence['hospDxDetailDto']['hospReceiptDetailDto']['createdAt'].substring(11, 16) + ')';
//                     } else {
//                         spanPersonalStatus.innerText = '수납 완료 ';
//                         paymentCompleteCount++;
//
//                         paymentCompleteAmount += personalSequence['hospDxDetailDto']['hospReceiptDetailDto']['amount'];
//                         spanPersonalStatusTime.innerText = '(' + personalSequence['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto']['createdAt'].substring(11, 16) + ')';
//
//                         // console.log(paymentCompleteCount);
//                         // console.log(paymentCompleteAmount);
//                     }
//
//                     colPersonalSequenceListBox.appendChild(rowEachPersonalSequence);
//
//                     if (count < listCount) {
//                         // console.log(count + '-' + listCount);
//                         const rowBorder = document.querySelector('#template .rowBorder').cloneNode(true);
//                         colPersonalSequenceListBox.appendChild(rowBorder);
//                         count++;
//                     }
//
//                 }
//
//                 const spanPaymentCompleteCount = document.getElementById('spanPaymentCompleteCount');
//                 const colPaymentCompleteAmount = document.getElementById('colPaymentCompleteAmount');
//
//                 // if (paymentCompleteCount > 0) {
//                 spanPaymentCompleteCount.innerText = paymentCompleteCount + '건';
//                 colPaymentCompleteAmount.innerText = paymentCompleteAmount.toLocaleString('ko-KR') + '원';
//                 // } else {
//                 //     spanPaymentCompleteCount.innerText = paymentCompleteCount + '건';
//                 //     colPaymentCompleteAmount.innerText = paymentCompleteAmount.toLocaleString('ko-KR') + '원';
//                 // }
//
//             } else {
//                 colPersonalSequenceListBox.style.textAlign = 'center';
//                 colPersonalSequenceListBox.innerText = "해당일의 환자가 없습니다";
//             }
//
//
//         });
// }
//
// // 달력 UI 생성 및 이벤트 바인딩
// const initDatePicker = function () {
//     // const dateBox = document.querySelector('.col-2.py-3.text-center');
//     // const titleCol = dateBox.querySelector('.row:nth-child(1) .col');
//     // const displayCol = document.getElementById('localDateTime');
//     //
//     // // 달력 input 요소를 titleCol에 붙임
//     // titleCol.innerHTML = `
//     // <input
//     //   type="date"
//     //   id="datePicker"
//     //   class="form-control form-control-sm"
//     //   style="display:inline-block; width:auto; margin-left:0.5rem; background-color: rgb(223,225,229)"
//     // >`;
//     const picker = document.getElementById('datePicker');
//     const ptStatusDate = document.getElementById('ptStatusDate');
//     const spanReservationDate = document.getElementById('spanReservationDate');
//     const spanRegisterDate = document.getElementById('spanRegisterDate');
//
//
//     // 기본값 오늘 날짜 세팅
//     const today = new Date();
//     picker.value = toInputValue(today);
//     ptStatusDate.innerText = '(' + toDisplayText(today) + ')';
//     spanReservationDate.innerText = '(' + toDisplayText(today) + ')';
//     spanRegisterDate.innerText = '(' + toDisplayText(today) + ')';
//
//     personalSequence(toInputValue(today));
//     reservationByDate(toInputValue(today));
//     registerByDate(toInputValue(today));
//
//     // 사용자가 날짜 선택 시 화면 갱신
//     picker.addEventListener('change', function () {
//         if (!this.value) return;
//         const [yy, mm, dd] = this.value.split('-').map(Number);
//         const selected = new Date(yy, mm - 1, dd);
//         // displayCol.innerText = toDisplayText(selected);
//         ptStatusDate.innerText = '(' + toDisplayText(selected) + ')';
//         spanReservationDate.innerText = '(' + toDisplayText(selected) + ')';
//         spanRegisterDate.innerText = '(' + toDisplayText(selected) + ')';
//
//         personalSequence(toInputValue(selected));
//         reservationByDate(toInputValue(selected));
//         registerByDate(toInputValue(selected));
//
//     });
// };
//
//
// // 날짜 문자열 ↔ input value 포맷 변환 함수
// const toInputValue = function (date) {
//     const yy = date.getFullYear();
//     const mm = String(date.getMonth() + 1).padStart(2, '0');
//     const dd = String(date.getDate()).padStart(2, '0');
//     return `${yy}-${mm}-${dd}`;
// };
//
// // 화면 표시용 한글 날짜 문자열 생성 함수
// const toDisplayText = function (date) {
//     return `${date.getFullYear()}년 ${date.getMonth() + 1}월 ${date.getDate()}일`;
// };
//

// /hospital/js/exrelation/ExRelReservation.js

// 페이지 로드 시 초기화
window.addEventListener('DOMContentLoaded', function () {
    initDatePicker();
});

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

// 2) 개인 순서(대기/진료/수납) 리스트
function personalSequence(date) {
    fetch(`/api/hosp/exrelation/personalSequence?date=${date}`)
        .then(r => r.json())
        .then(list => {
            const countEl = document.getElementById('ptStatusCount');
            countEl.innerText = '총 ' + list.length + '건';
            const box = document.getElementById('colPersonalSequenceListBox');
            box.innerHTML = '';

            let paidCount = 0, paidAmount = 0;
            list.forEach((item, idx) => {
                const row = document.querySelector('#template .rowEachPersonalSequence').cloneNode(true);
                row.querySelector('.colPersonalName').innerText    = item.name;
                row.querySelector('.colPersonalStdNo').innerText   = item.studentNo;
                row.querySelector('.colPersonalBirth').innerText   = item.birth;
                row.querySelector('.colPersonalComment').innerText = item.comment;
                row.querySelector('.colPersonalDoc').innerText     = item.hospDocDto.name;

                const statusEl = row.querySelector('.spanPersonalStatus');
                const timeEl   = row.querySelector('.spanPersonalStatusTime');
                if (!item.enter) {
                    // — 대기중 클릭 시 진료전환 모달
                    statusEl.innerText = '대기 중 ';
                    statusEl.style.cursor = 'pointer';
                    statusEl.onclick = () => {
                        if (treatingExists) {
                            alert('이미 진료중인 환자가 있습니다.');
                        } else {
                            openTreatModal(item);
                        }
                    };
                    timeEl.innerText = '(' + item.createdAt.substring(11,16) + ')';

                } else if (item.hospDxDetailDto.id === 0) {
                    statusEl.innerText = '진료 중';
                    // 클릭 금지

                } else if (item.hospDxDetailDto.hospRxDetailDto?.print === false) {
                    // — 처방전 대기 클릭 시 발급 모달
                    statusEl.innerText = '처방전 대기 ';
                    statusEl.style.cursor = 'pointer';
                    statusEl.onclick = () => renderRx(item);
                    timeEl.innerText = '(' + item.hospDxDetailDto.hospRxDetailDto.createdAt.substring(11,16) + ')';

                } else if (item.hospDxDetailDto.hospReceiptDetailDto.hospPaymentDto.id === 0) {
                    // — 수납 대기 클릭 시 결제
                    statusEl.innerText = '수납 대기 ';
                    statusEl.style.cursor = 'pointer';
                    const receipt = item.hospDxDetailDto.hospReceiptDetailDto;
                    statusEl.onclick = () => startKakaoPay(receipt.id, receipt.amount, item.name, item.studentNo);
                    timeEl.innerText = '(' + receipt.createdAt.substring(11,16) + ')';

                } else {
                    statusEl.innerText = '수납 완료 ';
                    paidCount++;
                    paidAmount += item.hospDxDetailDto.hospReceiptDetailDto.amount;
                    timeEl.innerText = '(' + item.hospDxDetailDto.hospReceiptDetailDto.hospPaymentDto.createdAt.substring(11, 16) + ')';
                }

                box.appendChild(row);
                if (idx < list.length - 1) {
                    box.appendChild(document.querySelector('#template .rowBorder').cloneNode(true));
                }
            });

            document.getElementById('spanPaymentCompleteCount').innerText     = paidCount + '건';
            document.getElementById('colPaymentCompleteAmount').innerText   = paidAmount.toLocaleString('ko-KR') + '원';

            if (list.length === 0) {
                box.style.textAlign = 'center';
                box.innerText       = '해당일의 환자가 없습니다';
            }
        });
}

// 3) 예약자 리스트

function reservationByDate(date) {
    // ① 예약 목록 + 접수 목록 동시 조회
    Promise.all([
        fetch(`/api/hosp/exrelation/reservationList?date=${date}`).then(r => r.json()),
        fetch(`/api/hosp/exrelation/registerList?date=${date}`).then(r => r.json())
    ]).then(([resvList, regList]) => {
        const box = document.getElementById('colReservationDateListBox');
        box.innerHTML = '';

        // ② 접수된 학생 ID 집합으로 만들기
        const registeredStdIds = new Set(regList.map(r => r.stdId));

        resvList.forEach((resv, idx) => {
            const row = document.querySelector('#template .rowEachReservation').cloneNode(true);
            row.querySelector('.spanReservationName').innerText   = resv.name;
            row.querySelector('.spanReservationStdNo').innerText  = '(' + resv.studentNo + ')';
            row.querySelector('.colReservationTime').innerText    = resv.hospResTimeDetailDto.time.substring(0,5);
            row.querySelector('.colReservationDoc').innerText     = resv.hospResTimeDetailDto.hospDocDto.name;
            row.querySelector('.colReservationComment').innerText = resv.comment;

            const isRegistered = registeredStdIds.has(resv.stdId);

            if (isRegistered) {
                // ➤ 이미 접수된 경우: 버튼 제거 + 텍스트 회색화
                row.querySelector('.receiveBtn').remove();
                ['.spanReservationName', '.spanReservationStdNo',
                    '.colReservationTime', '.colReservationDoc',
                    '.colReservationComment']
                    .forEach(sel => row.querySelector(sel).classList.add('text-secondary'));
            } else {
                // ➤ 미접수 경우: 기존 모달 연결
                row.querySelector('.receiveBtn').onclick = () => openReceiveModal(resv, row);
            }

            box.appendChild(row);
            if (idx < resvList.length - 1) {
                box.appendChild(document.querySelector('#template .rowBorder').cloneNode(true));
            }
        });

        if (resvList.length === 0) {
            box.style.textAlign = 'center';
            box.innerText = '해당일의 예약자가 없습니다';
        }

        // 통계 텍스트
        document.getElementById('spanReservationCountDate').innerText  = resvList.length + '건';
        document.getElementById('spanTotalReservationCount').innerText = resvList.length;
    });
}
// function reservationByDate(date) {
//     fetch(`/api/hosp/exrelation/reservationList?date=${date}`)
//         .then(r => r.json())
//         .then(list => {
//             document.getElementById('spanReservationCountDate').innerText  = list.length + '건';
//             document.getElementById('spanTotalReservationCount').innerText = list.length;
//
//             const box = document.getElementById('colReservationDateListBox');
//             box.innerHTML = '';
//
//             list.forEach((resv, idx) => {
//                 // const row = document.querySelector('#template .rowEachReservation').cloneNode(true);
//                 const row = document.querySelector('#template .rowEachReservation').cloneNode(true);
//
//                 row.querySelector('.spanReservationName').innerText  = resv.name;
//                 row.querySelector('.spanReservationStdNo').innerText = '(' + resv.studentNo + ')';
//                 row.querySelector('.colReservationTime').innerText   = resv.hospResTimeDetailDto.time.substring(0,5);
//                 row.querySelector('.colReservationDoc').innerText    = resv.hospResTimeDetailDto.hospDocDto.name;
//                 row.querySelector('.colReservationComment').innerText= resv.comment;
//
//                 // 취소 버튼
//                 // row.querySelector('.reservationCancelBtn').onclick = () => {
//                 //     if (confirm('정말 예약을 취소하시겠습니까?')) {
//                 //         cancelReservation(resv.id);
//                 //     }
//                 // };
//
//                 // 접수 버튼 (클로저로 reservation 캡쳐)
//                 // row.querySelector('.receiveBtn').onclick = () => openReceiveModal(resv);
//                 row.querySelector('.receiveBtn').onclick = () => openReceiveModal(resv, row);
//
//                 box.appendChild(row);
//                 if (idx < list.length - 1) {
//                     box.appendChild(document.querySelector('#template .rowBorder').cloneNode(true));
//                 }
//             });
//
//             if (list.length === 0) {
//                 box.style.textAlign = 'center';
//                 box.innerText       = '해당일의 예약자가 없습니다';
//             }
//         });
// }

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

// 6) 접수 모달 열기 (reservation을 클로저로 캡쳐)
// function openReceiveModal(reservation) {
function openReceiveModal(reservation, row) {   // 모달에 환자 정보 세팅
    document.getElementById('recvName').innerText     = reservation.name;
    document.getElementById('recvStdNo').innerText    = reservation.studentNo;
    document.getElementById('recvDateTime').innerText =
        reservation.hospResTimeDetailDto.date + ' ' +
        reservation.hospResTimeDetailDto.time.substring(0,5);

    // 입력 필드 초기화
    document.getElementById('inputTemp').value       = '';
    document.getElementById('inputEmergency').checked = false;

    // 기존 핸들러 제거 & 새로운 핸들러 등록
    const oldBtn = document.getElementById('btnReceiveConfirm');
    const newBtn = oldBtn.cloneNode(true);
    oldBtn.replaceWith(newBtn);

    newBtn.addEventListener('click', async () => {
        const temp = parseFloat(document.getElementById('inputTemp').value);
        const isEmergency = document.getElementById('inputEmergency').checked;

        if (isNaN(temp)) {
            alert('정확한 체온을 입력해주세요.');
            return;
        }

        // 클로저로 캡쳐된 reservation 사용
        const payload = {
            stdId: reservation.stdId,
            temp: temp,
            isEr: isEmergency,
            comment: reservation.comment,
            // docId: 1
            docId: reservation.hospResTimeDetailDto.docId
        };

        console.log(payload);

        try {
            const resp = await fetch('/api/hosp/exrelation/reservationPtComing', {
                method:  'POST',
                headers: {'Content-Type':'application/json'},
                body:    JSON.stringify(payload)
            });
            if (!resp.ok) throw new Error(resp.status);

            alert('접수가 완료되었습니다.');
            bootstrap.Modal.getInstance(
                document.getElementById('modalReceive')
            ).hide();

            // 화면 갱신
            // const date = document.getElementById('datePicker').value;
            // personalSequence(date);
            // reservationByDate(date);
            // registerByDate(date);


            // ❶ 버튼 제거
            const btnCell = row.querySelector('.receiveBtn').parentElement;
            btnCell.innerHTML = '';

            // ❷ 텍스트를 회색으로 변경
            row.querySelector('.spanReservationName').classList.add('text-secondary');
            row.querySelector('.spanReservationStdNo').classList.add('text-secondary');
            row.querySelector('.colReservationTime').classList.add('text-secondary');
            row.querySelector('.colReservationDoc').classList.add('text-secondary');
            row.querySelector('.colReservationComment').classList.add('text-secondary');

            const date = document.getElementById('datePicker').value;
            // personalSequence(date);
            // reservationByDate(date);
            registerByDate(date);
            reservationByDate(date);

            // personalSequence(date);
        } catch (e) {
            console.error(e);
            alert('접수 처리 중 오류가 발생했습니다.');
        }
    });

    // 모달 표시
    bootstrap.Modal.getOrCreateInstance(
        document.getElementById('modalReceive')
    ).show();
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