window.addEventListener("DOMContentLoaded", () => {
    reservationCheck();
});

const renderReservation = function () {
    fetch(`/api/hosp/std/reservationCheck`)
        .then(response => response.json())
        .then(list => {

            if (list.length > 0) {

                const emptyReservationRow = document.getElementById('emptyReservationRow');
                emptyReservationRow.classList.add('d-none');

                const reservationCancelBtn = document.getElementById('reservationCancelBtn');
                reservationCancelBtn.classList.remove('d-none');

                const existReservationRow = document.getElementById('existReservationRow');
                existReservationRow.classList.remove('d-none');

                const colReservationListBox = document.getElementById('colReservationListBox');
                colReservationListBox.innerHTML = '';

                for (let res of list) {
                    const rowEachReservation = document.querySelector('#template .rowEachReservation').cloneNode(true);


                    const stdName = rowEachReservation.querySelector('.stdName');
                    stdName.innerText = res['name'];

                    const stdNo = rowEachReservation.querySelector('.stdNo');
                    stdNo.innerText = res[''];

                    const docName = rowEachReservation.querySelector('.docName');
                    docName.innerText = res['hospResTimeDetailDto']['hospDocDto'];

                    const resDate = rowEachReservation.querySelector('.resDate');
                    resDate.innerText = res['hospResTimeDetailDto']['date'];

                    const resTime = rowEachReservation.querySelector('.resTime');
                    resTime.innerText = res['hospResTimeDetailDto']['time'];

                    const resComment = rowEachReservation.querySelector('.resComment');
                    resComment.innerText = res['comment'];
                }
            } else {
                const emptyReservationRow = document.getElementById('emptyReservationRow');
                emptyReservationRow.classList.remove('d-none');

                const existReservationRow = document.getElementById('existReservationRow');
                existReservationRow.classList.add('d-none');
                const reservationCancelBtn = document.getElementById('reservationCancelBtn');
                reservationCancelBtn.classList.add('d-none');
            }

        });
};


// 9) 예약하기 클릭 → 모달 팝업 or 로그인
async function reservationCheck() {
    // if (!lastSelectedDate || !selectedBtn) return;
    if (!await checkSession()) {
        const cur = window.location.pathname + window.location.search;
        alert("로그인이 필요합니다.");
        return window.location.href = `/portal/studentLoginPage?redirectUrl=${encodeURIComponent(cur)}`;
    }

    renderReservation();

}

// 11) 세션 검사
async function checkSession() {
    try {
        const r = await fetch('/api/hosp/std/loginInfo');
        return r.ok;
    } catch {
        return false;
    }
}