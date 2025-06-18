window.addEventListener("DOMContentLoaded", () => {
    renderWaitingList();
    setInterval(renderWaitingList, 3000);
    renderToday();
    reservationToday();
    personalSequenceToday();
});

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
    fetch(`/api/hosp/exrelation/personalSequence`)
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
                    } else if (personalSequence['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto']['id']=== 0) {
                        spanPersonalStatus.innerText = '수납 대기 ';
                        spanPersonalStatusTime.innerText = '(' + personalSequence['hospDxDetailDto']['hospReceiptDetailDto']['createdAt'].substring(11, 16) + ')';
                    } else {
                        spanPersonalStatus.innerText = '수납 완료 ';
                        paymentCompleteCount++;

                        paymentCompleteAmount += personalSequence['hospDxDetailDto']['hospReceiptDetailDto']['amount'];
                        spanPersonalStatusTime.innerText = '(' + personalSequence['hospDxDetailDto']['hospReceiptDetailDto']['hospPaymentDto']['createdAt'].substring(11, 16) + ')';
                    }

                    colPersonalSequenceListBox.appendChild(rowEachPersonalSequence);

                    if (count < listCount) {
                        const rowBorder = document.querySelector('#template .rowBorder').cloneNode(true);
                        colPersonalSequenceListBox.appendChild(rowBorder);
                        count++;
                    }

                }

                const spanPaymentCompleteCount = document.getElementById('spanPaymentCompleteCount');
                const colPaymentCompleteAmount = document.getElementById('colPaymentCompleteAmount');

                spanPaymentCompleteCount.innerText = paymentCompleteCount + '건';
                colPaymentCompleteAmount.innerText = paymentCompleteAmount.toLocaleString('ko-KR') + '원';

            } else {
                colPersonalSequenceListBox.style.textAlign = 'center';
                colPersonalSequenceListBox.innerText = "해당일의 환자가 없습니다";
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
                    waitingStdDoc.innerText = '화타';

                    colWaitingListBox.appendChild(rowEachWaiting);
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