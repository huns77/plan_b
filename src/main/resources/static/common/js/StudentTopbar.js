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

// 센터 메뉴 ID ↔ 경로 매핑
const centerMap = {
    colJob:        'job',
    colBarrierFree:'barrierFree',
    colInternship: 'internship',
    colResidence:  'residence',
    colHospital:   'hospital',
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
    // studentLogoutAction();
    setActiveByPath();
    // configureActorRow();
    studentSessionCheck();
    handleKakaoConnectToggle(); // 카카오 연결 버튼 토글 추가
    handleLogoutToggle();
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

/** 기존 세션 체크 + 연결 버튼 토글 */
function handleKakaoConnectToggle() {
    fetch('/api/portal/auth/studentSessionCheck', { credentials: 'include' })
        .then(res => res.json())
        .then(json => {
            const connectDiv = document.getElementById('kakaoConnectDiv');
            if (json.login && !json.hasKakao) {
                connectDiv.classList.remove('d-none');
                connectDiv.querySelector('button').onclick = () => {
                    location.href = '/api/portal/auth/kakao/connect';
                };
            } else {
                connectDiv.classList.add('d-none');
            }
        });
}

/** 2) 로그아웃 핸들러 */
function handleLogoutToggle() {
    const logoutBtn = document.getElementById('studentLogoutBtn');
    logoutBtn.addEventListener('click', () => {
        fetch('/api/portal/auth/studentSessionCheck', { credentials: 'include' })
            .then(res => res.json())
            .then(json => {
                if (json.login && json.hasKakao) {
                    // 카카오 로그인된 유저는 카카오 로그아웃 페이지로
                    location.href = '/api/portal/auth/kakao/logout';
                } else {
                    // 일반 로그인된 유저는 서비스 세션만 무효화
                    fetch('/api/portal/auth/logout', {
                        method: 'POST',
                        credentials: 'include'
                    }).then(() => {
                        location.href = '/portal/studentLoginPage';
                    });
                }
            });
    });
}

