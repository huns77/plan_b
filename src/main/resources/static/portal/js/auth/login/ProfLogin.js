// window.addEventListener("DOMContentLoaded", () => {
//     profLoginAction();
// });
//
//
//
// const profLoginAction = function () {
//     document.getElementById('profLogin').onsubmit = (event) => {
//         event.preventDefault(); // 기본 submit 막기
//
//         const profLoginRequest = {
//             professorNo: document.getElementById('profIdInput').value,
//             password: document.getElementById('profPasswordInput').value,
//         };
//
//         fetch(`/api/portal/auth/profLoginProcess`, {
//             method: 'post',
//             headers: {
//                 'Content-Type': 'application/json'
//             },
//             body: JSON.stringify(profLoginRequest)
//         }).then(response => response.json())
//             .then(json => {
//                 // 처리
//                 const loginError = document.getElementById('loginError');
//                 if (json['result'] === false) {
//                     loginError.classList.remove('d-none');
//                 } else {
//                     // console.log(json['result']['center']);
//                     location.href = `/prof/job`;
//                     // if (json['result']['center'] === 'job') {
//                     //     location.href = `/prof/job`;
//                     // } else if (json['result']['center'] === 'barrierFree') {
//                     //     location.href = `/prof/barrierFree`;
//                     // } else if (json['result']['center'] === 'internship') {
//                     //     location.href = `/prof/internship`;
//                     // } else if (json['result']['center'] === 'residence') {
//                     //     location.href = `/prof/residence`;
//                     // } else if (json['result']['center'] === 'lifeEdu') {
//                     //     location.href = `/prof/lifeEdu`;
//                     // }
//
//                 }
//             });
//     }
// };


// File: ProfLogin.js

window.addEventListener("DOMContentLoaded", () => {
    profLoginAction();
    tryAutoLoginProf();
});

function profLoginAction() {
    const form = document.getElementById('profLogin');
    form.onsubmit = event => {
        event.preventDefault();

        const profLoginRequest = {
            professorNo: document.getElementById('profIdInput').value,
            password:    document.getElementById('profPasswordInput').value,
        };

        fetch(`/api/portal/auth/profLoginProcess`, {
            method: 'post',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(profLoginRequest)
        })
            .then(res => res.json())
            .then(json => {
                const loginError = document.getElementById('loginError');
                if (!json.result) {
                    loginError.classList.remove('d-none');
                } else {
                    // URL 파라미터로 넘어온 center가 있으면 우선 사용
                    const params    = new URLSearchParams(window.location.search);
                    const centerKey = params.get('center') || json.result.center;
                    // 기본 리다이렉트
                    window.location.href = `/prof/${centerKey}`;
                }
            });
    };
}

function tryAutoLoginProf() {
    const params = new URLSearchParams(window.location.search);
    const autoId = params.get('autoId');
    const autoPw = params.get('autoPw');
    if (autoId && autoPw) {
        // 자동 입력
        document.getElementById('profIdInput').value       = autoId;
        document.getElementById('profPasswordInput').value = autoPw;
        // 자동 제출
        document.getElementById('profLogin').dispatchEvent(
            new Event('submit', { cancelable: true, bubbles: true })
        );
    }
}
