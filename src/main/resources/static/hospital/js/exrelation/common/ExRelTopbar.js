window.addEventListener("DOMContentLoaded", () => {
    registerBtnAction();
    registerModalSubmitAction();
    modalReset();
});

const registerModalSubmitAction = function () {
    const submitRegister = document.getElementById('submitRegister');
    submitRegister.onclick = () => {
        registerPt();
    };
};

const modalReset = function () {
    const modalEl = document.getElementById('modalRegisterPt');

    modalEl.addEventListener('hidden.bs.modal', () => {
        // form 요소가 있다면 reset()
        const form = modalEl.querySelector('#registerForm');
        if (form) {
            form.reset();
            return;
        }
        // form 이 없을 경우, 개별 폼 컨트롤들을 모두 비우기
        modalEl.querySelectorAll('input, textarea, select').forEach(el => {
            if (el.tagName === 'SELECT') {
                el.selectedIndex = 0;
            } else {
                el.value = '';
            }
        });
    });
};

const registerPt = function () {
    const patientName    = document.getElementById('patientName').value;
    const patientStdNo   = document.getElementById('patientStdNo').value;
    const patientComment = document.getElementById('patientComment').value;
    const patientTempVal = parseFloat(document.getElementById('patientTemp').value);
    const patientIsEr    = document.getElementById('patientIsEr').value === 'true';

    const patient = {
        name:      patientName,
        studentNo: patientStdNo,
        comment:   patientComment,
        docId:     3,
        temp:      patientTempVal,
        er:        patientIsEr   // ← 여기 키를 "er" 로
    };



    console.log(patient);
    fetch(`/api/hosp/exrelation/registerPatient`, {
        method: `post`,
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(patient)
    }).then(response => response.json())
        .then(json => {
            console.log(json);
            if (json['result']) {
                hideModal();
                location.reload();
            } else {
                alert("학번과 이름을 정확히 입력해주세요");
            }
        });

}

const registerBtnAction = function () {
    const registerBtn = document.getElementById('registerBtn');
    registerBtn.onclick = () => {
        makeDate();
        popupModal();
    };
};

// 문자열("#modalRegisterPt") 대신, 실제 element 노드를 넘깁니다!
const popupModal = function () {
    const modalEl = document.getElementById('modalRegisterPt');
    const modalRegisterPt = bootstrap.Modal.getOrCreateInstance(modalEl, {});
    modalRegisterPt.show();
}

const hideModal = function () {
    const modalEl = document.getElementById('modalRegisterPt');
    const modalRegisterPt = bootstrap.Modal.getOrCreateInstance(modalEl, {});
    modalRegisterPt.hide();
}


// 오늘 날짜를 'YYYY-MM-DD' 형식으로 자동 채워주는 스크립트
const makeDate = function () {
    const today = new Date();
    const yyyy = today.getFullYear();
    const mm = String(today.getMonth() + 1).padStart(2, '0');
    const dd = String(today.getDate()).padStart(2, '0');

    const dateInput = document.getElementById('registerDate');
    dateInput.innerText = `${yyyy}-${mm}-${dd}`;
}