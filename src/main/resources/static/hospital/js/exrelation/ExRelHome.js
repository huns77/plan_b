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
            // console.log(list);

            const spanTotalRegisterCount = document.getElementById('spanTotalRegisterCount');
            spanTotalRegisterCount.innerText = list.length;
        });
}

const reservationToday = function () {
    fetch(`/api/hosp/exrelation/reservationList`)
        .then(response => response.json())
        .then(list => {
            // console.log(list);

            const spanTotalReservationCount = document.getElementById('spanTotalReservationCount');
            spanTotalReservationCount.innerText = list.length;
        });
}

const personalSequenceToday = function () {
    fetch(`/api/hosp/exrelation/personalSequence`)
        .then(response => response.json())
        .then(list => {

            const waitingList = list.filter(item =>
                item.hospDxDetailDto?.hospRxDetailDto?.print === false
            );

            const colRxWaitListBox = document.getElementById('colRxWaitListBox');
            colRxWaitListBox.innerHTML = '';

            const colRxWaitCount = document.getElementById('colRxWaitCount');
            colRxWaitCount.innerText = waitingList.length + '명';


            if (waitingList.length > 0) {
                waitingList.forEach((waitingForRx, index) => {

                    const rowEachRxWaiting = document.querySelector('#template .rowEachRxWaiting').cloneNode(true);

                    const rxWaitingName = rowEachRxWaiting.querySelector('.rxWaitingName');
                    rxWaitingName.innerText = waitingForRx['name'];

                    const rxWaitingStdNo = rowEachRxWaiting.querySelector('.rxWaitingStdNo');
                    rxWaitingStdNo.innerText = '(' + waitingForRx['studentNo'] + ')';

                    const spanRxWaitingTime = rowEachRxWaiting.querySelector('.spanRxWaitingTime');
                    spanRxWaitingTime.innerText = waitingForRx['hospDxDetailDto']['hospRxDetailDto']['createdAt'].substring(11, 16);

                    const colRxWaitingNamespace = rowEachRxWaiting.querySelector('.colRxWaitingNamespace');
                    colRxWaitingNamespace.onclick = () => {
                        renderRx(waitingForRx);
                    };

                    const rxPrinting = rowEachRxWaiting.querySelector('.rxPrinting');
                    rxPrinting.innerText = '발급';
                    rxPrinting.onclick = () => {
                        renderRx(waitingForRx);
                    };

                    colRxWaitListBox.appendChild(rowEachRxWaiting);

                    if (index < waitingList.length - 1) {
                        const rowBorderBottomLine = document
                            .querySelector('#template .rowBorderBottomLine')
                            .cloneNode(true);
                        colRxWaitListBox.appendChild(rowBorderBottomLine);
                    }

                });
            } else {
                colRxWaitListBox.style.textAlign = 'center';
                colRxWaitListBox.innerText = "처방전 발급 대기 중인 환자가 없습니다";
            }


            // 수납 대기
            const receiptList = list.filter(item =>
                item.hospDxDetailDto?.hospRxDetailDto?.print === true &&
                item.hospDxDetailDto?.hospReceiptDetailDto?.hospPaymentDto?.createdAt === null
            );


            const colReceiptWaitingListBox = document.getElementById('colReceiptWaitingListBox');
            colReceiptWaitingListBox.innerHTML = '';

            const colReceiptWaitCount = document.getElementById('colReceiptWaitCount');
            colReceiptWaitCount.innerText = receiptList.length + '명';


            if (receiptList.length > 0) {
                receiptList.forEach((waitingPay, index) => {
                    const rowEachReceiptWaiting = document.querySelector('#template .rowEachReceiptWaiting').cloneNode(true);

                    const receiptWaitingName = rowEachReceiptWaiting.querySelector('.receiptWaitingName');
                    receiptWaitingName.innerText = waitingPay['name'];

                    const receiptWaitingStdNo = rowEachReceiptWaiting.querySelector('.receiptWaitingStdNo');
                    receiptWaitingStdNo.innerText = '(' + waitingPay['studentNo'] + ')';

                    const receiptWaitingAmount = rowEachReceiptWaiting.querySelector('.receiptWaitingAmount');
                    receiptWaitingAmount.innerText = waitingPay['hospDxDetailDto']['hospReceiptDetailDto']['amount'].toLocaleString('ko-KR') + '원';

                    const spanReceiptWaitingTime = rowEachReceiptWaiting.querySelector('.spanReceiptWaitingTime');
                    spanReceiptWaitingTime.innerText = waitingPay['hospDxDetailDto']['hospReceiptDetailDto']['createdAt'].substring(11, 16);

                    colReceiptWaitingListBox.appendChild(rowEachReceiptWaiting);

                    if (index < receiptList.length - 1) {
                        const rowBorderBottomLine = document
                            .querySelector('#template .rowBorderBottomLine')
                            .cloneNode(true);
                        colReceiptWaitingListBox.appendChild(rowBorderBottomLine);
                    }

                });
            } else {
                colReceiptWaitingListBox.style.textAlign = 'center';
                colReceiptWaitingListBox.innerText = "수납 대기 중인 환자가 없습니다";
            }


            // 수납 완료
            const payedList = list.filter(item =>
                item['hospDxDetailDto'] &&
                item['hospDxDetailDto']['id'] !== 0 &&
                item['hospDxDetailDto']['hospReceiptDetailDto'] &&
                item['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto'] &&
                item['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto']['id'] !== 0
            );

            const spanPayedCount = document.getElementById('spanPayedCount');
            spanPayedCount.innerText = '(' + payedList.length + '건)';

            if (payedList.length > 0) {
                let sum = 0;
                payedList.forEach((payment, index) => {
                    sum += payment['hospDxDetailDto']['hospReceiptDetailDto']['amount'];
                })

                const totalPaymentPrice = document.getElementById('totalPaymentPrice');
                totalPaymentPrice.innerText = sum.toLocaleString('ko-KR') + '원';
            }


        });
}


const renderRx = function (info) {

    const modalForHomeLabel = document.getElementById('modalForHomeLabel');
    modalForHomeLabel.innerHTML = '';

    const modalTitleName = document.querySelector('#template .modalTitleName').cloneNode(true);
    modalTitleName.innerText = info['name'] + ' 처방전 발행';

    modalForHomeLabel.appendChild(modalTitleName);

    const modalBodyBox = document.getElementById('modalBodyBox');
    modalBodyBox.innerHTML = '';

    const rowEachRx = document.querySelector('#template .rowEachRx').cloneNode(true);

    const modalStdNo = rowEachRx.querySelector('.modalStdNo');
    modalStdNo.innerText = info['studentNo'];

    const modalGender = rowEachRx.querySelector('.modalGender');
    modalGender.innerText = info['gender'] === 'M' ? '남' : '여';

    modalBodyBox.appendChild(rowEachRx);

    const colModalHomeFooterBox = document.getElementById('colModalHomeFooterBox')
    colModalHomeFooterBox.innerHTML = '';

    const rowEachModalHomeFooter = document.querySelector('#template .rowEachModalHomeFooter').cloneNode(true);
    const colModalHomeFooterText = rowEachModalHomeFooter.querySelector('.colModalHomeFooterText');
    colModalHomeFooterText.innerText = "처방전을 발급하시겠습니까?";

    colModalHomeFooterBox.appendChild(rowEachModalHomeFooter);

    const submitRegister = document.getElementById('submitRegister');
    submitRegister.onclick = () => {
        printRx(info['stdId']);
    };

    popupModalForHome(info);
};

const popupModalForHome = function (info) {
    const modalEl = document.getElementById('modalForHome');
    const modalForHome = bootstrap.Modal.getOrCreateInstance(modalEl, {});
    modalForHome.show();

    const submitRegister = modalEl.querySelector('#submitRegister');
    submitRegister.onclick = () => {
        printRx(info);
    };
};


const printRx = function (info) {
    // console.log(stdId);
    const hospRx = {};
    hospRx['id'] = info['hospDxDetailDto']['hospReceiptDetailDto']['id'];

    fetch(`/api/hosp/exrelation/printRx`, {
        method: 'PATCH',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(hospRx)
    })
        .then(response => response.json())
        .then(json => {
            hideModal();
            location.reload();
        });

};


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
            // console.log(json);

            // list.sort((a, b) => (b.enter === true) - (a.enter === true));
            const entered = json.filter(item =>
                item.enter === true
            );

            const treatingStdName = document.getElementById('treatingStdName');
            if (entered.length > 0) { // entered 배열에 항목이 있는지 확인
                treatingStdName.innerText = entered[0].name + '(' + entered[0]['studentNo'] + ') 진료 중'; // 첫 번째 항목의 name 속성 접근
            } else {
                treatingStdName.innerText = '진료중인 환자 없음';
            }

            const list = json.filter(item =>
                item.enter === false &&
                item['cancel'] === false );

            const colWaitingListBox = document.getElementById('colWaitingListBox');
            colWaitingListBox.innerHTML = '';

            if (list.length > 0) {
                const listCount = list.length;
                let count = 1;

                const waitingCount = document.getElementById('colWaitingCount');
                waitingCount.innerText = list.length + '명';

                for (let patient of list) {
                    const rowEachWaiting = document.querySelector('#template .rowEachWaiting').cloneNode(true);

                    const colWaitingNameStdNo = rowEachWaiting.querySelector('.colWaitingNameStdNo');
                    colWaitingNameStdNo.onclick = () => {

                    };

                    const spanWaitingStdNo = rowEachWaiting.querySelector('.spanWaitingStdNo');
                    spanWaitingStdNo.innerText = '- (' + patient['studentNo'] + ')';

                    const spanWaitingStdName = rowEachWaiting.querySelector('.spanWaitingStdName');
                    spanWaitingStdName.innerText = patient['name'];

                    const spanWaitingTime = rowEachWaiting.querySelector('.spanWaitingTime');
                    spanWaitingTime.innerText = patient['createdAt'].substring(11, 16);

                    const badgeWaitingEr = rowEachWaiting.querySelector('.badgeWaitingEr');
                    badgeWaitingEr.innerText = patient['er'] === true ? '응급' : '';

                    // const spanEr = rowEachWaiting.querySelector('.spanEr');
                    // if (patient['er'] === true) {
                    //     spanEr.innerText = '긴급';
                    // }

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
                rowEachWaiting.style.textAlign = 'center';
                spanWaitingStdName.innerText = '대기자가 없습니다';
                colWaitingListBox.appendChild(rowEachWaiting);
            }
        });
};
