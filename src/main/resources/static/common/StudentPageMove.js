window.addEventListener("DOMContentLoaded", () => {
    // studentUnivBtnAction();

    studentLoginBtnAction();
    centerBtnAction();
    studentLogoutAction();
});


// const studentLoginBtnAction = function () {
//     const studentLoginBtn = document.getElementById('studentLoginBtn')
//     studentLoginBtn.onclick = () => {
//         // 현재 페이지 주소를 encodeURIComponent로 인코딩
//         const redirectUrl = encodeURIComponent(window.location.pathname + window.location.search);
//         location.href = `/portal/studentLoginPage?redirectUrl=${redirectUrl}`;
//     };
// };


const studentLoginBtnAction = function () {
    const studentLoginBtn = document.getElementById('studentLoginBtn');
    studentLoginBtn.onclick = () => {
        // 현재 페이지 전체 경로
        const currentPath = window.location.pathname;
        const redirectUrl = encodeURIComponent(currentPath + window.location.search);

        console.log(`${loginPage}?redirectUrl=${redirectUrl}`);

        // 평생교육원 페이지라면 exRelationLoginPage, 아니면 studentLoginPage
        let loginPage = '/portal/studentLoginPage';
        if (currentPath.startsWith('/exRelation/lifeEduStudent')) {
            loginPage = '/portal/exRelationLoginPage';
        }

        location.href = `${loginPage}?redirectUrl=${redirectUrl}`;
    };
};

const centerMap = {
    colJob: 'job',
    colBarrierFree: 'barrierFree',
    colInternship: 'internship',
    colResidence: 'residence',
    colLifeEdu: 'exRelation/lifeEduStudent'
};

const centerBtnAction = function () {
    Object.entries(centerMap).forEach(([id, center]) => {
        const DOM = document.getElementById(id);
        if (DOM) DOM.onclick = () => goToCenter(center);
    });
};

function goToCenter(center) {
    window.location.href = `/${center}`;
}



// const studentLogoutAction = function () {
//     const studentLogoutBtn = document.getElementById('studentLogoutBtn');
//     studentLogoutBtn.onclick = () => {
//         // 1) 현재 페이지 전체 경로(쿼리 포함)를 저장
//         const returnUrl = window.location.pathname + window.location.search;
//
//         // 2) 서버에 로그아웃 요청 (GET)
//         fetch('/api/portal/auth/studentLogout', {
//             method: 'GET',
//             credentials: 'include'
//         }).finally(() => {
//             // 3) 로그아웃 후, 저장해 둔 경로로 다시 이동
//             window.location.href = returnUrl;
//         });
//     };
// };

const studentLogoutAction = function () {
    const studentLogoutBtn = document.getElementById('studentLogoutBtn');
    studentLogoutBtn.onclick = () => {
        // 1) 현재 페이지 전체 경로(쿼리 포함)를 저장
        const returnUrl = window.location.pathname + window.location.search;
        console.log(returnUrl);

        // 2) 평생교육원인지 확인
        const currentPath = window.location.pathname;
        const isEduPage = currentPath.startsWith('/exRelation/lifeEduStudent');

        // 3) 페이지에 맞는 로그아웃 엔드포인트 선택
        const logoutEndpoint = isEduPage
            ? '/api/portal/auth/exRelationLogout'
            : '/api/portal/auth/studentLogout';

        // 4) 서버에 로그아웃 요청 (GET)
        fetch(logoutEndpoint, {
            method: 'GET',
            credentials: 'include'
        })
            .finally(() => {
                // 5) 로그아웃 후, 원래 페이지로 돌아가기
                window.location.href = returnUrl;
            });
    };
};
//
// const studentUnivBtnAction = function () {
//     const univBtn = document.getElementById('univBtn');
//     univBtn.onclick = () => {
//         location.href = '/';
//         studentSessionCheck();
//     };
//
// };

