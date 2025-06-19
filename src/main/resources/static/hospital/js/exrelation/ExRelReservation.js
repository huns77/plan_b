// DOMContentLoaded 시 initDatePicker 실행
window.addEventListener('DOMContentLoaded', function () {
    initDatePicker();
});

const registerByDate = function (date) {
    fetch(`/api/hosp/exrelation/registerList?date=${date}`)
        .then(response => response.json())
        .then(list => {
            console.log(list);

            const colRegisterListBox = document.getElementById("colRegisterListBox");
            colRegisterListBox.innerHTML = '';

            const spanTotalRegisterCount = document.getElementById('spanTotalRegisterCount');
            spanTotalRegisterCount.innerText = list.length;

            const spanRegisterCountDate = document.getElementById('spanRegisterCountDate');
            spanRegisterCountDate.innerText = list.length + '건';

            if (list.length > 0) {
                const listCount = list.length;
                let count = 1;

                for (let register of list) {
                    const rowEachRegister = document.querySelector("#template .rowEachRegister").cloneNode(true);

                    const registerName = rowEachRegister.querySelector('.registerName');
                    registerName.innerText = register['name'];

                    const registerStdNo = rowEachRegister.querySelector('.registerStdNo');
                    registerStdNo.innerText = '(' + register['studentNo'] + ')';

                    const colRegisterTime = rowEachRegister.querySelector('.colRegisterTime');
                    colRegisterTime.innerText = register['createdAt'].substring(11, 16);

                    const colRegisterDoc = rowEachRegister.querySelector('.colRegisterDoc');
                    colRegisterDoc.innerText = register['hospDocDto']['name'];

                    const colRegisterComment = rowEachRegister.querySelector('.colRegisterComment');
                    colRegisterComment.innerText = register['comment'];

                    colRegisterListBox.appendChild(rowEachRegister);

                    if (count < listCount) {
                        // console.log(count + '-' + listCount);
                        const rowBorder = document.querySelector('#template .rowBorder').cloneNode(true);
                        colRegisterListBox.appendChild(rowBorder);
                        count++;
                    }
                }

            } else {
                colRegisterListBox.style.textAlign = 'center';
                colRegisterListBox.innerText = "해당일의 접수자가 없습니다";
            }

        });
};

const reservationByDate = function (date) {
    fetch(`/api/hosp/exrelation/reservationList?date=${date}`)
        .then(response => response.json())
        .then(list => {
            // console.log(list);

            const spanReservationCountDate = document.getElementById('spanReservationCountDate');
            spanReservationCountDate.innerText = list.length + '건';

            const spanTotalReservationCount = document.getElementById('spanTotalReservationCount');
            spanTotalReservationCount.innerText = list.length;

            const colReservationDateListBox = document.getElementById('colReservationDateListBox');
            colReservationDateListBox.innerHTML = '';

            if (list.length > 0) {
                const listCount = list.length;
                let count = 1;

                for (let reservation of list) {

                    const rowEachReservation = document.querySelector('#template .rowEachReservation').cloneNode(true);

                    const spanReservationName = rowEachReservation.querySelector('.spanReservationName');
                    spanReservationName.innerText = reservation['name'];

                    const spanReservationStdNo = rowEachReservation.querySelector('.spanReservationStdNo');
                    spanReservationStdNo.innerText = '(' + reservation['studentNo'] + ')';

                    const colReservationTime = rowEachReservation.querySelector('.colReservationTime');
                    colReservationTime.innerText = reservation['hospResTimeDetailDto']['time'].substring(0, 5);

                    const colReservationDoc = rowEachReservation.querySelector('.colReservationDoc');
                    colReservationDoc.innerText = reservation['hospResTimeDetailDto']['hospDocDto']['name'];

                    const colReservationComment = rowEachReservation.querySelector('.colReservationComment');
                    colReservationComment.innerText = reservation['comment'];

                    colReservationDateListBox.appendChild(rowEachReservation);

                    if (count < listCount) {
                        // console.log(count + '-' + listCount);
                        const rowBorder = document.querySelector('#template .rowBorder').cloneNode(true);
                        colReservationDateListBox.appendChild(rowBorder);
                        count++;
                    }
                }
            } else {
                colReservationDateListBox.style.textAlign = 'center';
                colReservationDateListBox.innerText = "해당일의 예약자가 없습니다";
            }
        });

};

const personalSequence = function (date) {
    fetch(`/api/hosp/exrelation/personalSequence?date=${date}`)
        .then(response => response.json())
        .then(list => {

            const ptStatusCount = document.getElementById('ptStatusCount');
            ptStatusCount.innerText = '총 ' + list.length + '건';

            const colPersonalSequenceListBox = document.getElementById('colPersonalSequenceListBox');
            colPersonalSequenceListBox.innerHTML = '';


            if (list.length > 0) {
                const listCount = list.length;
                let count = 1;

                let paymentCompleteCount = 0;
                let paymentCompleteAmount = 0;


                for (let personalSequence of list) {

                    const rowEachPersonalSequence = document.querySelector('#template .rowEachPersonalSequence').cloneNode(true);

                    const colPersonalName = rowEachPersonalSequence.querySelector('.colPersonalName');
                    colPersonalName.innerText = personalSequence['name'];

                    const colPersonalStdNo = rowEachPersonalSequence.querySelector('.colPersonalStdNo');
                    colPersonalStdNo.innerText = personalSequence['studentNo'];

                    const colPersonalBirth = rowEachPersonalSequence.querySelector('.colPersonalBirth');
                    colPersonalBirth.innerText = personalSequence['birth'];

                    const colPersonalComment = rowEachPersonalSequence.querySelector('.colPersonalComment');
                    colPersonalComment.innerText = personalSequence['comment'];

                    const colPersonalDoc = rowEachPersonalSequence.querySelector('.colPersonalDoc');
                    colPersonalDoc.innerText = personalSequence['hospDocDto']['name'];

                    const spanPersonalStatus = rowEachPersonalSequence.querySelector('.spanPersonalStatus');
                    const spanPersonalStatusTime = rowEachPersonalSequence.querySelector('.spanPersonalStatusTime');
                    if (personalSequence['enter'] === false) {
                        spanPersonalStatus.innerText = '대기 중 ';
                        spanPersonalStatusTime.innerText = '(' + personalSequence['createdAt'].substring(11, 16) + ')';
                    } else if (personalSequence['hospDxDetailDto']['id'] === 0) {
                        spanPersonalStatus.innerText = '진료 중 ';
                        // spanPersonalStatusTime.innerText = '(' + personalSequence['createdAt'] + ')';
                    } else if (personalSequence['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto']['id']=== 0) {
                        spanPersonalStatus.innerText = '수납 대기 ';
                        spanPersonalStatusTime.innerText = '(' + personalSequence['hospDxDetailDto']['hospReceiptDetailDto']['createdAt'].substring(11, 16) + ')';
                    } else {
                        spanPersonalStatus.innerText = '수납 완료 ';
                        paymentCompleteCount++;

                        paymentCompleteAmount += personalSequence['hospDxDetailDto']['hospReceiptDetailDto']['amount'];
                        spanPersonalStatusTime.innerText = '(' + personalSequence['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto']['createdAt'].substring(11, 16) + ')';

                        // console.log(paymentCompleteCount);
                        // console.log(paymentCompleteAmount);
                    }

                    colPersonalSequenceListBox.appendChild(rowEachPersonalSequence);

                    if (count < listCount) {
                        // console.log(count + '-' + listCount);
                        const rowBorder = document.querySelector('#template .rowBorder').cloneNode(true);
                        colPersonalSequenceListBox.appendChild(rowBorder);
                        count++;
                    }

                }

                const spanPaymentCompleteCount = document.getElementById('spanPaymentCompleteCount');
                const colPaymentCompleteAmount = document.getElementById('colPaymentCompleteAmount');

                // if (paymentCompleteCount > 0) {
                spanPaymentCompleteCount.innerText = paymentCompleteCount + '건';
                colPaymentCompleteAmount.innerText = paymentCompleteAmount.toLocaleString('ko-KR') + '원';
                // } else {
                //     spanPaymentCompleteCount.innerText = paymentCompleteCount + '건';
                //     colPaymentCompleteAmount.innerText = paymentCompleteAmount.toLocaleString('ko-KR') + '원';
                // }

            } else {
                colPersonalSequenceListBox.style.textAlign = 'center';
                colPersonalSequenceListBox.innerText = "해당일의 환자가 없습니다";
            }


        });
}

// 달력 UI 생성 및 이벤트 바인딩
const initDatePicker = function () {
    // const dateBox = document.querySelector('.col-2.py-3.text-center');
    // const titleCol = dateBox.querySelector('.row:nth-child(1) .col');
    // const displayCol = document.getElementById('localDateTime');
    //
    // // 달력 input 요소를 titleCol에 붙임
    // titleCol.innerHTML = `
    // <input
    //   type="date"
    //   id="datePicker"
    //   class="form-control form-control-sm"
    //   style="display:inline-block; width:auto; margin-left:0.5rem; background-color: rgb(223,225,229)"
    // >`;
    const picker = document.getElementById('datePicker');
    const ptStatusDate = document.getElementById('ptStatusDate');
    const spanReservationDate = document.getElementById('spanReservationDate');
    const spanRegisterDate = document.getElementById('spanRegisterDate');


    // 기본값 오늘 날짜 세팅
    const today = new Date();
    picker.value = toInputValue(today);
    ptStatusDate.innerText = '(' + toDisplayText(today) + ')';
    spanReservationDate.innerText = '(' + toDisplayText(today) + ')';
    spanRegisterDate.innerText = '(' + toDisplayText(today) + ')';

    personalSequence(toInputValue(today));
    reservationByDate(toInputValue(today));
    registerByDate(toInputValue(today));

    // 사용자가 날짜 선택 시 화면 갱신
    picker.addEventListener('change', function () {
        if (!this.value) return;
        const [yy, mm, dd] = this.value.split('-').map(Number);
        const selected = new Date(yy, mm - 1, dd);
        // displayCol.innerText = toDisplayText(selected);
        ptStatusDate.innerText = '(' + toDisplayText(selected) + ')';
        spanReservationDate.innerText = '(' + toDisplayText(selected) + ')';
        spanRegisterDate.innerText = '(' + toDisplayText(selected) + ')';

        personalSequence(toInputValue(selected));
        reservationByDate(toInputValue(selected));
        registerByDate(toInputValue(selected));

        // ⚡ 필요 시 AJAX 재호출:
        // fetch(`/api/...?date=${this.value}`)
        //   .then(res => res.json())
        //   .then(data => { /* 화면 리렌더링 */ });
    });
};


// 날짜 문자열 ↔ input value 포맷 변환 함수
const toInputValue = function (date) {
    const yy = date.getFullYear();
    const mm = String(date.getMonth() + 1).padStart(2, '0');
    const dd = String(date.getDate()).padStart(2, '0');
    return `${yy}-${mm}-${dd}`;
};

// 화면 표시용 한글 날짜 문자열 생성 함수
const toDisplayText = function (date) {
    return `${date.getFullYear()}년 ${date.getMonth() + 1}월 ${date.getDate()}일`;
};
