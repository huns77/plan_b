// window.addEventListener("DOMContentLoaded", () => {
//     exRelationLoginAction();
// });
//
// const exRelationLoginAction = function () {
//     document.getElementById('exRelationLogin').onsubmit = (event) => {
//         event.preventDefault(); // 기본 submit 막기
//
//         const exRelationLoginRequest = {
//             accountName: document.getElementById('exRelationIdInput').value,
//             password: document.getElementById('exRelationPasswordInput').value,
//         };
//
//         fetch(`/api/portal/auth/exRelationLoginProcess`, {
//             method: 'post',
//             headers: {
//                 'Content-Type': 'application/json'
//             },
//             body: JSON.stringify(exRelationLoginRequest)
//         }).then(response => response.json())
//             .then(json => {
//                 // 처리
//                 const loginError = document.getElementById('loginError');
//                 if (json['result'] === false) {
//                     loginError.classList.remove('d-none');
//                 } else {
//                     // loginError.classList.add('d-none');
//                     // const exRelationResponse = encodeURIComponent(JSON.stringify(json['result']));
//                     //
//                     // console.log(exRelationResponse['center']);
//                     console.log(json['result']['center']);
//
//                     if (json['result']['center'] === 'job') {
//                         location.href = `/exRelation/job`;
//                     } else if (json['result']['center'] === 'barrierFree') {
//                         location.href = `/exRelation/barrierFree`;
//                     } else if (json['result']['center'] === 'internship') {
//                         location.href = `/exRelation/internship`;
//                     } else if (json['result']['center'] === 'residence') {
//                         location.href = `/exRelation/residence`;
//                     } else if (json['result']['center'] === 'hospital') {
//                         location.href = `/exRelation/hospital`;
//                     } else if (json['result']['center'] === 'lifeEduStudent') {
//                         // location.href = `/exRelation/lifeEduStudent`;
//                         // redirectUrl이 있으면 해당 주소로, 없으면 기본값
//                         const params = new URLSearchParams(window.location.search);
//                         location.href = params.get('redirectUrl') || '/';
//                     } else if (json['result']['center'] === 'lifeEduInstructor') {
//                         location.href = `/exRelation/lifeEduInstructor`;
//                     }
//
//
//
//                 }
//             });
//     }
// };


// File: ExRelationLogin.js

window.addEventListener("DOMContentLoaded", () => {
    exRelationLoginAction();
    tryAutoLoginExternal();
});

function exRelationLoginAction() {
    const form = document.getElementById('exRelationLogin');
    form.onsubmit = event => {
        event.preventDefault();

        const req = {
            accountName: document.getElementById('exRelationIdInput').value,
            password:    document.getElementById('exRelationPasswordInput').value,
        };

        fetch(`/api/portal/auth/exRelationLoginProcess`, {
            method: 'post',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(req)
        })
            .then(res => res.json())
            .then(json => {
                const loginError = document.getElementById('loginError');
                if (!json.result) {
                    loginError.classList.remove('d-none');
                } else {
                    const params = new URLSearchParams(window.location.search);
                    // center 파라미터로 리다이렉트할 센터 결정
                    const centerKey   = params.get('center') || json.result.center;
                    // studentTopbar에서 넘어온 redirectUrl이 우선
                    const redirectUrl = params.get('redirectUrl');

                    // exRelation용 기본 경로
                    if (centerKey === 'lifeEduStudent') {
                        window.location.href = redirectUrl || '/';
                    } else {
                        window.location.href = `/exRelation/${centerKey}`;
                    }
                }
            });
    };
}

function tryAutoLoginExternal() {
    const params = new URLSearchParams(window.location.search);
    const autoId = params.get('autoId');
    const autoPw = params.get('autoPw');
    if (autoId && autoPw) {
        document.getElementById('exRelationIdInput').value       = autoId;
        document.getElementById('exRelationPasswordInput').value = autoPw;
        document.getElementById('exRelationLogin').dispatchEvent(
            new Event('submit', { cancelable: true, bubbles: true })
        );
    }
}
