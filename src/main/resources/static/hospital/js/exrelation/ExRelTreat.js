window.addEventListener("DOMContentLoaded", () => {
    renderWaitingList();
});

// const renderWaitingList = function () {
//     fetch(`/api/hosp/exrelation/waitingPTList`)
//         .then(response => response.json())
//         .then(list => {
//
//
//         });
// };
//


const renderWaitingList = function () {
    fetch(`/api/hosp/exrelation/waitingPTList`)
        .then(response => response.json())
        .then(list => {
            console.log(list);

            const colWaitingListBox = document.getElementById('colWaitingListBox');

            if (list.length > 0) {
                const listCount = list.length;
                let count = 1;

                const waitingCount = document.getElementById('colWaitingCount');
                waitingCount.innerText = list.length;

                for (let patient of list) {
                    const rowEachWaiting = document.querySelector('#template .rowEachWaiting').cloneNode(true);
                    const stdId = rowEachWaiting.querySelector('.colStdId');
                    stdId.innerText = patient['studentNo'];

                    const name = rowEachWaiting.querySelector('.colName');
                    name.innerText = patient['name'];

                    const gender = rowEachWaiting.querySelector('.colGender');
                    gender.innerText = patient['gender'] === 'M' ? '남' : '여';

                    const age = rowEachWaiting.querySelector('.colAge');
                    age.innerText = calculateAge(patient['birth']) + '세';

                    const comment = rowEachWaiting.querySelector('.colPTComment');
                    comment.innerText = patient['comment'];

                    const isEnter = rowEachWaiting.querySelector('.colIsEnter');
                    isEnter.innerText = patient['enter'] === true ? '진료중' : '대기중';

                    isEnter.onclick = () => {

                    };

                    colWaitingListBox.appendChild(rowEachWaiting);

                    rowEachWaiting.onclick = () => {
                        renderChart(patient['stdId']);
                    };

                    if (count < listCount) {
                        console.log(count + '-' + listCount);
                        const rowBorderBottomLine = document.querySelector('#template .rowBorderBottomLine').cloneNode(true);
                        colWaitingListBox.appendChild(rowBorderBottomLine);
                        count++;
                    }
                }

            } else {
                const rowEmptyWaiting = document.querySelector('#template .rowEmptyWaiting').cloneNode(true);
                colWaitingListBox.appendChild(rowEmptyWaiting);

            }
        });

};

const renderChart = function (stdId) {
    fetch(`/api/hosp/exrelation/personalChart?stdId=${stdId}`)
        .then(response => response.json())
        .then(json => {
            console.log(json);
        });
};

const calculateAge = function (birthDateString) {
    const today = new Date(); // 현재 날짜
    const birthDate = new Date(birthDateString); // 생년월일

    let age = today.getFullYear() - birthDate.getFullYear(); // 연도 차이로 1차 나이 계산
    const monthDifference = today.getMonth() - birthDate.getMonth(); // 월 차이

    // 생일이 지나지 않았거나, 생일이 이번 달이지만 아직 날짜가 오지 않았다면 1살을 뺍니다.
    if (monthDifference < 0 || (monthDifference === 0 && today.getDate() < birthDate.getDate())) {
        age--;
    }
    return age;
}