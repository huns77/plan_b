window.addEventListener("DOMContentLoaded", () => {
    renderWaitingList();
    setInterval(renderWaitingList, 3000);
    renderToday();
    reservationToday();
    registerToday();
    personalSequenceToday();
});


const registerToday = function () {
    fetch(`/api/hosp/exrelation/registerList`)
        .then(response => response.json())
        .then(list => {
            console.log(list);

            const spanTotalRegisterCount = document.getElementById('spanTotalRegisterCount');
            spanTotalRegisterCount.innerText = list.length;
        });
}

const reservationToday = function () {
    fetch(`/api/hosp/exrelation/reservationList`)
        .then(response => response.json())
        .then(list => {
            console.log(list);

            const spanTotalReservationCount = document.getElementById('spanTotalReservationCount');
            spanTotalReservationCount.innerText = list.length;
        });
}

const personalSequenceToday = function () {
    fetch(`/api/hosp/exrelation/personalSequence?date=2025-06-18`)
        .then(response => response.json())
        .then(list => {

            // const ptStatusCount = document.getElementById('ptStatusCount');
            // ptStatusCount.innerText = '총 ' + list.length + '건';


            // 1) 수납 대기인 항목만 필터링
            const waitingList = list.filter(item =>
                item['hospDxDetailDto'] &&
                item['hospDxDetailDto']['id'] !== 0 &&
                item['hospDxDetailDto']['hospReceiptDetailDto'] &&
                item['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto'] &&
                item['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto']['id'] === 0
            );

            // 2) 결과 확인
            // console.log('수납 대기 항목들:', waitingList);

            // 3) UI에 뿌려주고 싶다면, 기존 코드에서 list 대신 waitingList 사용
            const colRxWaitListBox = document.getElementById('colRxWaitListBox');
            colRxWaitListBox.innerHTML = '';

            const colReceiptWaitingListBox = document.getElementById('colReceiptWaitingListBox');
            colReceiptWaitingListBox.innerHTML = '';

            const colRxWaitCount = document.getElementById('colRxWaitCount');
            colRxWaitCount.innerText = waitingList.length + '명';

            const colReceiptWaitCount = document.getElementById('colReceiptWaitCount');
            colReceiptWaitCount.innerText = waitingList.length + '명';

            if (waitingList.length > 0) {
                waitingList.forEach((waitingForRxAndPay, index) => {

                    // console.log(waitingForRxAndPay);

                    const listCount = waitingForRxAndPay.length;
                    let count = 1;

                    const rowEachRxWaiting = document.querySelector('#template .rowEachRxWaiting').cloneNode(true);


                    const rxWaitingName = rowEachRxWaiting.querySelector('.rxWaitingName');
                    rxWaitingName.innerText = waitingForRxAndPay['name'];

                    const rxWaitingStdNo = rowEachRxWaiting.querySelector('.rxWaitingStdNo');
                    rxWaitingStdNo.innerText = '(' + waitingForRxAndPay['studentNo'] + ')';

                    const rxWaitingDoc = rowEachRxWaiting.querySelector('.rxWaitingDoc');
                    rxWaitingDoc.innerText = waitingForRxAndPay['hospDocDto']['name'];

                    colRxWaitListBox.appendChild(rowEachRxWaiting);

                    if (index < waitingList.length - 1) {
                        const rowBorderBottomLine = document
                            .querySelector('#template .rowBorderBottomLine')
                            .cloneNode(true);
                        colRxWaitListBox.appendChild(rowBorderBottomLine);
                    }

                    const rowEachReceiptWaiting = document.querySelector('#template .rowEachReceiptWaiting').cloneNode(true);

                    const receiptWaitingName = rowEachReceiptWaiting.querySelector('.receiptWaitingName');
                    receiptWaitingName.innerText = waitingForRxAndPay['name'];

                    const receiptWaitingStdNo = rowEachReceiptWaiting.querySelector('.receiptWaitingStdNo');
                    receiptWaitingStdNo.innerText = '(' + waitingForRxAndPay['studentNo'] + ')';

                    const receiptWaitingAmount = rowEachReceiptWaiting.querySelector('.receiptWaitingAmount');
                    receiptWaitingAmount.innerText = waitingForRxAndPay['hospDxDetailDto']['hospReceiptDetailDto']['amount'].toLocaleString('ko-KR') + '원';

                    colReceiptWaitingListBox.appendChild(rowEachReceiptWaiting);

                    if (index < waitingList.length - 1) {
                        const rowBorderBottomLine = document
                            .querySelector('#template .rowBorderBottomLine')
                            .cloneNode(true);
                        colReceiptWaitingListBox.appendChild(rowBorderBottomLine);
                    }

                });
            } else {
                colRxWaitListBox.style.textAlign = 'center';
                colRxWaitListBox.innerText = "처방전 발급 대기 중인 환자가 없습니다";

                colReceiptWaitingListBox.style.textAlign = 'center';
                colReceiptWaitingListBox.innerText = "납부 대기 중인 환자가 없습니다";
            }


            // 1) 수납 대기인 항목만 필터링
            const payedList = list.filter(item =>
                item['hospDxDetailDto'] &&
                item['hospDxDetailDto']['id'] !== 0 &&
                item['hospDxDetailDto']['hospReceiptDetailDto'] &&
                item['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto'] &&
                item['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto']['id'] !== 0
            );

            // console.log(payedList);

            const spanPayedCount = document.getElementById('spanPayedCount');
            spanPayedCount.innerText = '(' + payedList.length + '건)';

            if (payedList.length > 0) {
                let sum = 0;
                payedList.forEach((payment, index) => {
                    sum += payment['hospDxDetailDto']['hospReceiptDetailDto']['amount'];
                })

                // console.log(sum);

                const totalPaymentPrice = document.getElementById('totalPaymentPrice');
                totalPaymentPrice.innerText = sum.toLocaleString('ko-KR') + '원';
            }


        });
}

const renderToday = function () {
    const localDateTime = document.getElementById('localDateTime');
    // 기본값 오늘 날짜 세팅
    const today = new Date();
    localDateTime.innerText = toDisplayText(today);
};

// 화면 표시용 한글 날짜 문자열 생성 함수
const toDisplayText = function (date) {
    return `${date.getFullYear()}년 ${date.getMonth() + 1}월 ${date.getDate()}일`;
};

const renderWaitingList = function () {
    fetch(`/api/hosp/exrelation/waitingAndTreatPTList`)
        .then(response => response.json())
        .then(json => {
            console.log(json);

            // list.sort((a, b) => (b.enter === true) - (a.enter === true));
            const entered = json.filter(item => item.enter === true);
            const treatingStdName = document.getElementById('treatingStdName');
            if (entered.length > 0) { // entered 배열에 항목이 있는지 확인
                treatingStdName.innerText = entered[0].name + '(' + entered[0]['studentNo'] + ') 진료 중'; // 첫 번째 항목의 name 속성 접근
            } else {
                treatingStdName.innerText = '진료중인 환자 없음';
            }

            const list = json.filter(item => item.enter === false);

            const colWaitingListBox = document.getElementById('colWaitingListBox');
            colWaitingListBox.innerHTML = '';

            if (list.length > 0) {
                const listCount = list.length;
                let count = 1;

                const waitingCount = document.getElementById('colWaitingCount');
                waitingCount.innerText = list.length + '명';

                for (let patient of list) {
                    const rowEachWaiting = document.querySelector('#template .rowEachWaiting').cloneNode(true);
                    const spanWaitingStdNo = rowEachWaiting.querySelector('.spanWaitingStdNo');
                    spanWaitingStdNo.innerText = '(' + patient['studentNo'] + ')';

                    const spanWaitingStdName = rowEachWaiting.querySelector('.spanWaitingStdName');
                    spanWaitingStdName.innerText = patient['name'];

                    const spanEr = rowEachWaiting.querySelector('.spanEr');
                    if (patient['er'] === true) {
                        spanEr.innerText = '긴급';
                    }

                    const waitingStdDoc = rowEachWaiting.querySelector('.waitingStdDoc');
                    waitingStdDoc.innerText = patient['hospDocDto']['name'];

                    colWaitingListBox.appendChild(rowEachWaiting);

                    if (count < listCount) {
                        // console.log(count + '-' + listCount);
                        const rowBorderBottomLine = document.querySelector('#template .rowBorderBottomLine').cloneNode(true);
                        colWaitingListBox.appendChild(rowBorderBottomLine);
                        count++;
                    }
                }

            } else {
                const waitingCount = document.getElementById('colWaitingCount');
                waitingCount.innerText = '0명';

                const rowEachWaiting = document.querySelector('#template .rowEachWaiting').cloneNode(true);
                const spanWaitingStdName = rowEachWaiting.querySelector('.spanWaitingStdName');
                spanWaitingStdName.innerText = '대기자가 없습니다';
                colWaitingListBox.appendChild(rowEachWaiting);
            }
        });
};