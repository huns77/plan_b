window.addEventListener("DOMContentLoaded", () => {
    renderWaitingList();
    setInterval(renderWaitingList, 3000);
    renderToday();
});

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