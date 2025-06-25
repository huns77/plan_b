// window.addEventListener("DOMContentLoaded", () => {
//     // portalBtnAction();
//     studentSessionCheck();
//     configureActorRow();
// });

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
//
// // 1) 센터별 표시할 배우(엑터) 목록 정의
// const actorVisibilityMap = {
//     job:        ['actorAdmin', 'actorExternal'],
//     barrierFree:['actorAdmin'],
//     internship: ['actorAdmin', 'actorProfessor', 'actorExternal'],
//     residence:  ['actorAdmin'],
//     hosp:       ['actorExternal'],
//     'exRelation/lifeEduStudent': ['actorAdmin', 'actorLecturer']
// };
//
// // 2) 로그인 후 리다이렉트용 배우 페이지 경로 매핑
// const actorPathMap = {
//     actorAdmin:     'adminPage',
//     actorProfessor: 'professorPage',
//     actorExternal:  'externalPage',
//     actorLecturer:  'lecturerPage'
// };
//
// function configureActorRow() {
//     const path = window.location.pathname;          // e.g. "/job/..."
//     const centerKey = Object.values(centerMap)
//         .find(seg => path.startsWith('/' + seg));
//     const visibleActors = actorVisibilityMap[centerKey] || [];
//
//     // (A) 모든 배우-item 숨기기
//     document.querySelectorAll('.actor-item').forEach(el => {
//         el.style.display = 'none';
//     });
//
//     // (B) 보여줄 배우만 보이게, 링크 세팅
//     visibleActors.forEach(actorId => {
//         const wrapper = document.getElementById(actorId);
//         if (!wrapper) return;
//         // 1) 보이기
//         wrapper.style.display = 'inline-block';
//
//         // 2) <a> 태그 href 설정:
//         //    "/{센터경로}/{배우페이지경로}?redirect={현재URL}"
//         const anchor = wrapper.querySelector('a');
//         if (anchor) {
//             const actorPage = actorPathMap[actorId];
//             const redirect = encodeURIComponent(window.location.pathname + window.location.search);
//             anchor.href = `/${centerKey}/${actorPage}?redirectUrl=${redirect}`;
//         }
//     });
// }
//

// File: StudentTopbar.js

// 센터 메뉴 ID ↔ 경로 매핑
const centerMap = {
    colJob:        'job',
    colBarrierFree:'barrierFree',
    colInternship: 'internship',
    colResidence:  'residence',
    colHospital:   'hosp',
    colLifeEdu:    'exRelation/lifeEduStudent'
};

// 배우(엑터) 표시 매핑: 센터 키 ↔ 보일 actor-item ID 배열
const actorVisibilityMap = {
    job:        ['actorAdmin', 'actorExternal'],
    barrierFree:['actorAdmin'],
    internship: ['actorAdmin', 'actorProfessor', 'actorExternal'],
    residence:  ['actorAdmin'],
    hosp:       ['actorExternal'],
    'exRelation/lifeEduStudent': ['actorAdmin', 'actorLecturer']
};

// 배우(엑터) 페이지 경로 매핑
const actorPathMap = {
    actorAdmin:     'adminPage',
    actorProfessor: 'professorPage',
    actorExternal:  'externalPage',
    actorLecturer:  'lecturerPage'
};

window.addEventListener("DOMContentLoaded", () => {
    studentUnivBtnAction();
    studentLoginBtnAction();
    centerBtnAction();
    studentLogoutAction();
    setActiveByPath();
    // configureActorRow();
    studentSessionCheck();
});

// “올림포스 대학교” 로고 클릭 → 홈으로
function studentUnivBtnAction() {
    const univBtn = document.getElementById('univBtn');
    if (!univBtn) return;
    univBtn.onclick = () => {
        window.location.href = '/';
    };
}

// 학생 로그인 버튼 클릭 → 해당 센터 로그인 페이지로
function studentLoginBtnAction() {
    const btn = document.getElementById('studentLoginBtn');
    if (!btn) return;
    btn.onclick = () => {
        const currentPath = window.location.pathname;
        const redirectUrl = encodeURIComponent(currentPath + window.location.search);
        let loginPage = '/portal/studentLoginPage';
        if (currentPath.startsWith('/exRelation/lifeEduStudent')) {
            loginPage = '/portal/exRelationLoginPage';
        }
        window.location.href = `${loginPage}?redirectUrl=${redirectUrl}`;
    };
}

// (A) 클릭 시 메뉴 밑줄 처리 + 페이지 이동
function centerBtnAction() {
    Object.keys(centerMap).forEach(id => {
        const el = document.getElementById(id);
        if (!el) return;
        el.style.cursor = 'pointer';
        el.addEventListener('click', () => {
            // 모든 메뉴 밑줄 제거
            Object.keys(centerMap).forEach(otherId => {
                const other = document.getElementById(otherId);
                if (other) other.style.borderBottom = '';
            });
            // 클릭된 메뉴에만 밑줄
            el.style.borderBottom = '4px solid #3495ac';
            // 페이지 이동
            window.location.href = `/${centerMap[id]}`;
        });
    });
}

// (B) 페이지 로드시 URL 경로에 맞춰 메뉴 밑줄 세팅
function setActiveByPath() {
    const path = window.location.pathname;
    Object.entries(centerMap).forEach(([id, seg]) => {
        const el = document.getElementById(id);
        if (!el) return;
        if (path.startsWith(`/${seg}`)) {
            el.style.borderBottom = '4px solid #3495ac';
        } else {
            el.style.borderBottom = '';
        }
    });
}
//
// // 배우(엑터) 메뉴 보이기/숨기기 및 링크 설정
// function configureActorRow() {
//     // 센터 키 찾기
//     const path = window.location.pathname;
//     const centerKey = Object.values(centerMap)
//         .find(seg => path.startsWith(`/${seg}`));
//     const visible = actorVisibilityMap[centerKey] || [];
//
//     // 모든 actor-item 숨기기
//     document.querySelectorAll('.actor-item').forEach(el => {
//         el.style.display = 'none';
//     });
//
//     // 보일 actor만 표시하고 링크 설정
//     visible.forEach(actorId => {
//         const wrapper = document.getElementById(actorId);
//         if (!wrapper) return;
//         wrapper.style.display = 'inline-block';
//
//         const anchor = wrapper.querySelector('a');
//         if (!anchor) return;
//
//         anchor.target = '_blank';
//
//         if (actorId === 'actorAdmin') {
//             let href = `/portal/adminLoginPage?center=${centerKey}`;
//
//             if (centerKey === 'job') {
//                 href += `&autoId=A202501001&autoPw=11111111`;
//             } else if (centerKey === 'barrierFree') {
//                 href += `&autoId=A202502001&autoPw=11111111`;
//             } else if (centerKey === 'internship') {
//                 href += `&autoId=A202503001&autoPw=11111111`;
//             } else if (centerKey === 'residence') {
//                 href += `&autoId=A202504001&autoPw=11111111`;
//             }
//             anchor.href = href;
//         } else if (actorId === 'actorExternal') {
//             let href = `/portal/exRelationLoginPage?center=${centerKey}`;
//
//             if (centerKey === 'job') {
//                 href += `&autoId=E202501001&autoPw=1111`;
//             } else if (centerKey === 'internship') {
//                 href += `&autoId=E202303001&autoPw=11111111`;
//             }
//             anchor.href = href;
//         } else if (actorId === 'actorProfessor') {
//
//             anchor.href = `/portal/profLoginPage?center=${centerKey}`
//                 + `&autoId=P202503001&autoPw=11111111`
//                 + `&redirectUrl=${encodeURIComponent(window.location.pathname)}`;
//         } else {
//             // 다른 엑터 페이지 링크
//             const actorPage = actorPathMap[actorId];
//             const redirect = encodeURIComponent(path + window.location.search);
//             anchor.href = `/${centerKey}/${actorPage}?redirectUrl=${redirect}`;
//         }
//     });
// }

// 학생 로그아웃 버튼
function studentLogoutAction() {
    const btn = document.getElementById('studentLogoutBtn');
    if (!btn) return;
    btn.onclick = () => {
        const returnUrl = window.location.pathname + window.location.search;
        const isEdu = returnUrl.startsWith('/exRelation/lifeEduStudent');
        const logoutEndpoint = isEdu
            ? '/api/portal/auth/exRelationLogout'
            : '/api/portal/auth/studentLogout';

        fetch(logoutEndpoint, { method: 'GET', credentials: 'include' })
            .finally(() => {
                window.location.href = returnUrl;
            });
    };
}

// // 세션 체크 (로그인/로그아웃 버튼 토글)
// function studentSessionCheck() {
//     const path = window.location.pathname;
//     const isEdu = path.startsWith('/exRelation/lifeEduStudent');
//     const url = isEdu
//         ? '/api/portal/auth/exRelationSessionCheck'
//         : '/api/portal/auth/studentSessionCheck';
//
//     fetch(url, { method: 'GET', credentials: 'include' })
//         .then(res => res.json())
//         .then(json => {
//             const loginBtn  = document.getElementById('studentLoginBtn');
//             const logoutBtn = document.getElementById('studentLogoutBtn');
//             if (json.login) {
//                 loginBtn.classList.add('d-none');
//                 logoutBtn.classList.remove('d-none');
//             } else {
//                 loginBtn.classList.remove('d-none');
//                 logoutBtn.classList.add('d-none');
//             }
//         });
// }
