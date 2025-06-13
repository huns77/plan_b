window.addEventListener("DOMContentLoaded", () => {
    // portalBtnAction();
    studentSessionCheck();
});


//
// const portalBtnAction = function () {
//     const portalBtn = document.getElementById('portalBtn');
//     portalBtn.onclick = () => {
//         location.href = `/portal/mainPage`;
//     };
// };

// const studentSessionCheck = function () {
//
//     fetch('/api/portal/auth/studentSessionCheck', {
//         method: 'GET',
//         credentials: 'include' // 세션 쿠키 반드시 포함!
//     })
//         .then(response => response.json())
//         .then(json => {
//             if (json['login']) {
//                 document.getElementById('studentLoginBtn').classList.add('d-none');
//                 document.getElementById('studentLogoutBtn').classList.remove('d-none');
//             } else {
//                 document.getElementById('studentLoginBtn').classList.remove('d-none');
//                 document.getElementById('studentLogoutBtn').classList.add('d-none');
//             }
//         });
// };
//
// const studentSessionCheck = function () {
//     // 1) 현재 페이지 경로
//     const currentPath = window.location.pathname;
//
//     // 2) 호출할 세션 체크 URL 결정
//     let sessionCheckUrl = '/api/portal/auth/studentSessionCheck';
//     if (currentPath.startsWith('/exRelation/lifeEduStudent')) {
//         sessionCheckUrl = '/api/portal/auth/exRelationSessionCheck';
//     }
//
//     // 3) fetch 요청
//     fetch(sessionCheckUrl, {
//         method: 'GET',
//         credentials: 'include'
//     })
//         .then(resp => resp.json())
//         .then(json => {
//             if (json.login) {
//                 document.getElementById('studentLoginBtn').classList.add('d-none');
//                 document.getElementById('studentLogoutBtn').classList.remove('d-none');
//             } else {
//                 document.getElementById('studentLoginBtn').classList.remove('d-none');
//                 document.getElementById('studentLogoutBtn').classList.add('d-none');
//             }
//         });
// };

const studentSessionCheck = function () {
    const currentPath = window.location.pathname;
    const isEduPage = currentPath.startsWith('/exRelation/lifeEduStudent');

    const sessionCheckUrl = isEduPage
        ? '/api/portal/auth/exRelationSessionCheck'
        : '/api/portal/auth/studentSessionCheck';

    fetch(sessionCheckUrl, {
        method: 'GET',
        credentials: 'include'
    })
        .then(resp => resp.json())
        .then(json => {
            // 두 줄로 나눌 때는 <br> 사용
            const loginHtml  = isEduPage
                ? '평생교육원<br> Login'
                : 'Login';
            const logoutHtml = isEduPage
                ? '평생교육원<br> Logout'
                : 'Logout';

            const loginBtn  = document.getElementById('studentLoginBtn');
            const logoutBtn = document.getElementById('studentLogoutBtn');

            // innerHTML에 <br> 포함
            loginBtn.innerHTML  = loginHtml;
            logoutBtn.innerHTML = logoutHtml;

            if (json.login) {
                loginBtn.classList.add('d-none');
                logoutBtn.classList.remove('d-none');
            } else {
                loginBtn.classList.remove('d-none');
                logoutBtn.classList.add('d-none');
            }
        });
};