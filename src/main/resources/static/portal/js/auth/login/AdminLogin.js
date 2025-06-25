// window.addEventListener("DOMContentLoaded", () => {
//     adminLoginAction();
// });
//
// const adminLoginAction = function () {
//     document.getElementById('adminLogin').onsubmit = (event) => {
//         event.preventDefault(); // 기본 submit 막기
//
//         const adminLoginRequest = {
//             administrationNo: document.getElementById('adminIdInput').value,
//             password: document.getElementById('adminPasswordInput').value,
//         };
//
//         fetch(`/api/portal/auth/adminLoginProcess`, {
//             method: 'post',
//             headers: {
//                 'Content-Type': 'application/json'
//             },
//             body: JSON.stringify(adminLoginRequest)
//         }).then(response => response.json())
//             .then(json => {
//                 // 처리
//                 const loginError = document.getElementById('loginError');
//                 if (json['result'] === false) {
//                     loginError.classList.remove('d-none');
//                 } else {
//                     console.log(json['result']['center']);
//
//                     if (json['result']['center'] === 'job') {
//                         location.href = `/admin/job`;
//                     } else if (json['result']['center'] === 'barrierFree') {
//                         location.href = `/admin/barrierFree`;
//                     } else if (json['result']['center'] === 'internship') {
//                         location.href = `/admin/internship`;
//                     } else if (json['result']['center'] === 'residence') {
//                         location.href = `/admin/residence`;
//                     } else if (json['result']['center'] === 'lifeEdu') {
//                         location.href = `/admin/lifeEdu`;
//                     }
//
//                 }
//             });
//     }
// };


window.addEventListener("DOMContentLoaded", () => {
    adminLoginAction();
    tryAutoLogin();
});

const adminLoginAction = function () {
    const form = document.getElementById('adminLogin');

    form.onsubmit = (event) => {
        event.preventDefault();

        const adminLoginRequest = {
            administrationNo: document.getElementById('adminIdInput').value,
            password:        document.getElementById('adminPasswordInput').value,
        };

        // 로그인 처리 요청
        fetch(`/api/portal/auth/adminLoginProcess`, {
            method: 'post',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(adminLoginRequest)
        })
            .then(res => res.json())
            .then(json => {
                const loginError = document.getElementById('loginError');
                if (!json.result) {
                    loginError.classList.remove('d-none');
                } else {
                    // 쿼리 파라미터로 받은 센터 우선
                    const params = new URLSearchParams(window.location.search);
                    const centerParam = params.get('center') || json.result.center;
                    // 최종 리다이렉트
                    location.href = `/admin/${centerParam}`;
                }
            });
    };
};

// 자동 로그인 시도: URLSearchParams 에 autoId, autoPw 가 있으면
function tryAutoLogin() {
    const params = new URLSearchParams(window.location.search);
    const autoId = params.get('autoId');
    const autoPw = params.get('autoPw');
    if (autoId && autoPw) {
        // 1) 입력 필드 채우기
        document.getElementById('adminIdInput').value       = autoId;
        document.getElementById('adminPasswordInput').value = autoPw;
        // 2) form submit 트리거
        document.getElementById('adminLogin').dispatchEvent(
            new Event('submit', { cancelable: true, bubbles: true })
        );
    }
}
