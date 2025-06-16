window.addEventListener("DOMContentLoaded", () => {
    renderWaitingList();
    treatFin();
    // renderChart();
});


const renderWaitingList = function () {
    fetch(`/api/hosp/exrelation/waitingPTList`)
        .then(response => response.json())
        .then(list => {
            console.log(list);

            list.sort((a, b) => (b.enter === true) - (a.enter === true));

            const colWaitingListBox = document.getElementById('colWaitingListBox');
            colWaitingListBox.innerHTML = '';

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

                    const isEnter = rowEachWaiting.querySelector('.btnIsEnter');
                    if (patient['enter'] === true) {
                        isEnter.innerText = '진료중';
                        renderChart(patient);
                        roomEmpty = false;
                    } else {
                        isEnter.innerText = '대기';
                        if (roomEmpty === undefined) {
                            roomEmpty = true;
                        }
                    }

                    const er = rowEachWaiting.querySelector('.colEr');
                    if (patient['er'] === true) {
                        er.innerText = '긴급';
                    }

                    const waitingBtn = rowEachWaiting.querySelector('.waitingBtn');
                    waitingBtn.onclick = () => {
                        roomEmpty = true;
                        waitingBtnAction(patient['id'])
                    }

                    const treatBtn = rowEachWaiting.querySelector('.treatBtn');
                    treatBtn.onclick = () => {
                        if (roomEmpty === true) {
                            roomEmpty = false;
                            treatBtnAction(patient['id'], patient['stdId']);
                        } else {
                            alert("진료 중인 환자가 있습니다");
                            // console.log("진료실에 사람이 있습니다");
                        }
                    };

                    // if (patient['enter'] === true) {
                        // 진료 중이면 맨 위로
                        // colWaitingListBox.prepend(rowEachWaiting);
                    // } else {
                        // 대기 중이면 아래로
                        colWaitingListBox.appendChild(rowEachWaiting);
                    // }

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

const waitingBtnAction = function (ptId) {
    console.log("waiting");
    console.log(ptId);

    fetch(`/api/hosp/exrelation/waitingPt?ptId=${ptId}`)
        .then(response => response.json())
        .then(json => {
            console.log(json);
        });
    renderWaitingList();
};

let roomEmpty;

const treatBtnAction = function (ptId, stdId) {
    console.log("treat");
    console.log(ptId);

    fetch(`/api/hosp/exrelation/enteringPt?ptId=${ptId}`)
        .then(response => response.json())
        .then(json => {
            console.log(json);
        });
    renderWaitingList();
    // renderChart(stdId);
};

const renderChart = function (patient) {
    console.log(patient);

    // if (patient === undefined) {
    //     const chartStdId = document.getElementById('chartStdId');
    //     chartStdId.innerText = '진료 중인 환자가 없습니다';
    //     return;
    // }
    // console.log('renderChart' + stdId);
    fetch(`/api/hosp/exrelation/personalChart?stdId=${patient['stdId']}`)
        .then(response => response.json())
        .then(json => { 
            console.log(json);
            const chartStdId = document.getElementById('chartStdId');
            chartStdId.innerText = patient['studentNo'];

            const chartStdName = document.getElementById('chartStdName');
            chartStdName.innerText = patient['name'];

            const chartGender = document.getElementById('chartGender');
            chartGender.innerText = patient['gender'] === 'M' ? '남, ' : '여, ';

            const chartAge = document.getElementById('chartAge');
            chartAge.innerText = calculateAge(patient['birth']) + '세';

            const chartBirth = document.getElementById('chartBirth');
            chartBirth.innerText = '(' + patient['birth'] + ')';

            const chartTemperature = document.getElementById('chartTemperature');
            chartTemperature.innerText = "체온" + patient['temp'];


            const colChartVisitHistoryListBox = document.getElementById('colChartVisitHistoryListBox');
            colChartVisitHistoryListBox.innerHTML = '';


            const rowChartVisitHistoryToday = document.querySelector("#template .rowChartVisitHistoryToday").cloneNode(true);

            const spanChartVisitHistoryTodayDate = rowChartVisitHistoryToday.querySelector('.spanChartVisitHistoryTodayDate');
            let today = new Date();

            let year = today.getFullYear(); // 년도

            let month = today.getMonth() + 1;  // 월
            month = month < 10 ? '0' + month : month;

            let date = today.getDate();  // 날짜
            date = date < 10 ? '0' + date : date;

            let day = today.getDay();  // 요일
            const daysOfWeek = ['일', '월', '화', '수', '목', '금', '토'];
            let dayName = daysOfWeek[day];

            spanChartVisitHistoryTodayDate.innerText = year + '-' + month + '-' + date;

            const spanChartVisitHistoryTodayDay = rowChartVisitHistoryToday.querySelector('.spanChartVisitHistoryTodayDay');
            spanChartVisitHistoryTodayDay.innerText = "(" + dayName + " - 오늘)";

            colChartVisitHistoryListBox.appendChild(rowChartVisitHistoryToday);

            const rowBorderBottomLine = document.querySelector('#template .rowBorderBottomLine').cloneNode(true);
            colChartVisitHistoryListBox.appendChild(rowBorderBottomLine);


        });
};

const treatFin = function () {
    const colTreatFin = document.getElementById('colTreatFin');
    colTreatFin.onclick = () => {
        treatFinAction();
    };
};

const treatFinAction = function () {
    roomEmpty = true;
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