// DOMContentLoaded 시 initDatePicker 실행
window.addEventListener('DOMContentLoaded', function () {
    initDatePicker();
});

const personalSequence = function (date) {
    fetch(`/api/hosp/exrelation/personalSequence?date=${date}`)
        .then(response => response.json())
        .then(list => {

            // 수납 대기
            const receiptList = list.filter(item =>
                item.hospDxDetailDto?.hospRxDetailDto?.print === true &&
                item.hospDxDetailDto?.hospReceiptDetailDto?.hospPaymentDto?.createdAt === null
            );

            const payedList = list.filter(item =>
                item['hospDxDetailDto'] &&
                item['hospDxDetailDto']['id'] !== 0 &&
                item['hospDxDetailDto']['hospReceiptDetailDto'] &&
                item['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto'] &&
                item['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto']['id'] !== 0
            );

            console.log(receiptList);
            console.log(payedList);


            const spanPaymentCompleteCount = document.getElementById('spanPaymentCompleteCount');
            spanPaymentCompleteCount.innerText = payedList.length + ' 건';

            const colPaymentCompleteAmount = document.getElementById('colPaymentCompleteAmount');

            const spanTotalReservationCount = document.getElementById('spanTotalReservationCount');

            const colPersonalSequenceListBox = document.getElementById('colPersonalSequenceListBox');
            colPersonalSequenceListBox.innerHTML = '';

            if (receiptList.length === 0 && payedList.length === 0) {
                colPersonalSequenceListBox.style.textAlign = 'center';
                colPersonalSequenceListBox.innerText = " 없습니다";
                colPaymentCompleteAmount.innerText = '0원';
                    spanTotalReservationCount.innerText = receiptList.length;
                return;
            }

            const ptStatusCount = document.getElementById('ptStatusCount');
            ptStatusCount.innerText = receiptList.length + payedList.length;


            spanTotalReservationCount.innerText = receiptList.length;


            if (receiptList.length > 0) {
                receiptList.forEach((waitingPay, index) => {
                    const rowEachPersonalSequence = document.querySelector('#template .rowEachPersonalSequence').cloneNode(true);

                    const colPersonalName = rowEachPersonalSequence.querySelector('.colPersonalName');
                    colPersonalName.innerText = waitingPay['name'];

                    const colPersonalStdNo = rowEachPersonalSequence.querySelector('.colPersonalStdNo');
                    colPersonalStdNo.innerText = waitingPay['studentNo'];

                    const colPersonalBirth = rowEachPersonalSequence.querySelector('.colPersonalBirth');
                    colPersonalBirth.innerText = waitingPay['birth'];

                    const colPersonalDoc = rowEachPersonalSequence.querySelector('.colPersonalDoc');
                    colPersonalDoc.innerText = waitingPay['hospDocDto']['name'];

                    const colPersonalAmount = rowEachPersonalSequence.querySelector('.colPersonalAmount');
                    colPersonalAmount.innerText = waitingPay['hospDxDetailDto']['hospReceiptDetailDto']['amount'].toLocaleString('ko-KR') + '원';

                    const spanPersonalStatus = rowEachPersonalSequence.querySelector('.spanPersonalStatus');
                    spanPersonalStatus.innerText = '납부 대기';

                    const spanPersonalStatusTime = rowEachPersonalSequence.querySelector('.spanPersonalStatusTime');
                    spanPersonalStatusTime.innerText = '(' + waitingPay['hospDxDetailDto']['hospReceiptDetailDto']['createdAt'].substring(11, 16) + ')';

                    colPersonalSequenceListBox.appendChild(rowEachPersonalSequence);

                    if (index < receiptList.length - 1) {
                        const rowBorder = document
                            .querySelector('#template .rowBorder')
                            .cloneNode(true);
                        colPersonalSequenceListBox.appendChild(rowBorder);
                    }

                });
            } else {
                colPersonalSequenceListBox.style.textAlign = 'center';
                colPersonalSequenceListBox.innerText = "납부 대기 중인 환자가 없습니다";
            }

            if (payedList.length === 0) {
                colPaymentCompleteAmount.innerText = '0원';
                return
            }

            const rowEmpty = document.querySelector('#template .rowEmpty').cloneNode(true);
            colPersonalSequenceListBox.appendChild(rowEmpty);

            // 수납 완료
            let paymentCompleteAmount = 0;
            if (payedList.length > 0) {


                payedList.forEach((payment, index) => {
                    const rowEachPersonalSequence = document.querySelector('#template .rowEachPersonalSequence').cloneNode(true);

                    const colPersonalName = rowEachPersonalSequence.querySelector('.colPersonalName');
                    colPersonalName.innerText = payment['name'];

                    const colPersonalStdNo = rowEachPersonalSequence.querySelector('.colPersonalStdNo');
                    colPersonalStdNo.innerText = payment['studentNo'];

                    const colPersonalBirth = rowEachPersonalSequence.querySelector('.colPersonalBirth');
                    colPersonalBirth.innerText = payment['birth'];

                    const colPersonalDoc = rowEachPersonalSequence.querySelector('.colPersonalDoc');
                    colPersonalDoc.innerText = payment['hospDocDto']['name'];

                    const colPersonalAmount = rowEachPersonalSequence.querySelector('.colPersonalAmount');
                    colPersonalAmount.innerText = payment['hospDxDetailDto']['hospReceiptDetailDto']['amount'].toLocaleString('ko-KR') + '원';
                    paymentCompleteAmount += payment['hospDxDetailDto']['hospReceiptDetailDto']['amount'];

                    const spanPersonalStatus = rowEachPersonalSequence.querySelector('.spanPersonalStatus');
                    spanPersonalStatus.innerText = '납부 완료';

                    const spanPersonalStatusTime = rowEachPersonalSequence.querySelector('.spanPersonalStatusTime');
                    spanPersonalStatusTime.innerText = '(' + payment['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto']['createdAt'].substring(11, 16) + ')';

                    colPersonalSequenceListBox.appendChild(rowEachPersonalSequence);

                    if (index < payedList.length - 1) {
                        const rowBorder = document
                            .querySelector('#template .rowBorder')
                            .cloneNode(true);
                        colPersonalSequenceListBox.appendChild(rowBorder);
                    }

                });
            } else {
                // colPersonalSequenceListBox.style.textAlign = 'center';
                // colPersonalSequenceListBox.innerText = "납부 완료한 환자가 없습니다";


            }
            colPaymentCompleteAmount.innerText = paymentCompleteAmount.toLocaleString('ko-KR') + '원';



            // if (payedList.length > 0) {
            //     let sum = 0;
            //     payedList.forEach((payment, index) => {
            //         sum += payment['hospDxDetailDto']['hospReceiptDetailDto']['amount'];
            //     })
            //
            //     const totalPaymentPrice = document.getElementById('totalPaymentPrice');
            //     totalPaymentPrice.innerText = sum.toLocaleString('ko-KR') + '원';
            // }

        });
}

// 달력 UI 생성 및 이벤트 바인딩
const initDatePicker = function () {
    const picker = document.getElementById('datePicker');
    const ptStatusDate = document.getElementById('ptStatusDate');

    // 기본값 오늘 날짜 세팅
    const today = new Date();
    picker.value = toInputValue(today);
    ptStatusDate.innerText = '(' + toDisplayText(today) + ')';

    personalSequence(toInputValue(today));

    // 사용자가 날짜 선택 시 화면 갱신
    picker.addEventListener('change', function () {
        if (!this.value) return;
        const [yy, mm, dd] = this.value.split('-').map(Number);
        const selected = new Date(yy, mm - 1, dd);
        ptStatusDate.innerText = '(' + toDisplayText(selected) + ')';

        personalSequence(toInputValue(selected));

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