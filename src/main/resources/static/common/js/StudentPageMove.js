window.addEventListener("DOMContentLoaded", () => {
    studentUnivBtnAction();
    studentLoginBtnAction();
    centerBtnAction();    // 수정된 함수
    studentLogoutAction();
    setActiveByPath();    // 수정된 함수
});




const studentLoginBtnAction = function () {
    const studentLoginBtn = document.getElementById('studentLoginBtn');
    studentLoginBtn.onclick = () => {
        // 현재 페이지 전체 경로
        const currentPath = window.location.pathname;
        const redirectUrl = encodeURIComponent(currentPath + window.location.search);


        // 평생교육원 페이지라면 exRelationLoginPage, 아니면 studentLoginPage
        let loginPage = '/portal/studentLoginPage';
        if (currentPath.startsWith('/exRelation/lifeEduStudent')) {
            loginPage = '/portal/exRelationLoginPage';
        }

        location.href = `${loginPage}?redirectUrl=${redirectUrl}`;
    };
};

// 공통 맵 (colHospital도 추가!)
const centerMap = {
    colJob:        'job',
    colBarrierFree:'barrierFree',
    colInternship: 'internship',
    colResidence:  'residence',
    colHospital:   'hosp',
    colLifeEdu:    'exRelation/lifeEduStudent'
};

// (A) 클릭 시 inline 스타일 토글 + 페이지 이동
function centerBtnAction() {
    // centerMap 키(메뉴 ID) 순회
    Object.keys(centerMap).forEach(id => {
        const el = document.getElementById(id);
        if (!el) return;
        el.style.cursor = 'pointer';        // CSS 대신 JS로 cursor 설정
        el.addEventListener('click', () => {
            // 1) 모든 메뉴 밑줄 제거
            Object.keys(centerMap).forEach(otherId => {
                const other = document.getElementById(otherId);
                if (other) other.style.borderBottom = '';
            });
            // 2) 클릭된 메뉴에만 밑줄
            el.style.borderBottom = '4px solid #3495ac';
            // 3) 페이지 이동
            window.location.href = `/${centerMap[id]}`;
        });
    });
}

// (B) 페이지 로드시 URL에 맞춰 밑줄 세팅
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
const studentUnivBtnAction = function () {
    const univBtn = document.getElementById('univBtn');
    univBtn.onclick = () => {
        location.href = '/';
        studentSessionCheck();
    };

};

