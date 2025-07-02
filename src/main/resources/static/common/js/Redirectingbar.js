window.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll('.actor-item a').forEach(link => {
        const type        = link.dataset.actorType;      // student, admin, prof, exRelation
        const center      = link.dataset.center || '';
        const role        = link.dataset.role   || '';    // 강사 등
        const autoId      = link.dataset.autoId || '';
        const autoPw      = link.dataset.autoPw || '';
        const redirectUrl = link.dataset.redirectUrl || '/';

        // 로그인 페이지 결정
        let loginPageUrl;
        switch (type) {
            case 'student':   loginPageUrl = '/portal/studentLoginPage';   break;
            case 'admin':     loginPageUrl = '/portal/adminLoginPage';     break;
            case 'prof':      loginPageUrl = '/portal/profLoginPage';      break;
            case 'exRelation':loginPageUrl = '/portal/exRelationLoginPage';break;
            default: return;
        }

        // 쿼리 파라미터 조립
        const params = new URLSearchParams();
        if (center)    params.append('center',    center);
        if (role)      params.append('role',      role);
        if (autoId)    params.append('autoId',    autoId);
        if (autoPw)    params.append('autoPw',    autoPw);
        params.append('redirectUrl', redirectUrl);

        link.href   = `${loginPageUrl}?${params.toString()}`;
        // link.target = '_blank';
    });
});



window.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll('.actor-item a').forEach(link => {
        // 기존 href/target 세팅 로직…
        // (생략)

        // 학생 페이지만 클릭 시 세션 체크
        if (link.dataset.actorType === 'student') {
            link.addEventListener('click', event => {
                event.preventDefault();  // 기본 이동 막기
                // 1) 세션 체크 호출
                fetch('/api/portal/auth/studentSessionCheck', {
                    method: 'GET',
                    credentials: 'include'
                })
                    .then(res => res.json())
                    .then(json => {
                        if (json.login) {
                            // 이미 로그인된 상태 → 홈으로
                            window.location.href = '/';
                        } else {
                            // 비로그인 상태 → 기존 링크로 이동
                            window.location.href = link.href;
                        }
                    })
                    .catch(() => {
                        // 에러 시에도 로그인 페이지로 보내기
                        window.location.href = link.href;
                    });
            });
        }
    });
});



// 당근마켓 주황색
const carrotOrange = "#FFFF00";

// 모든 링크에 대해 이벤트 바인딩
document.addEventListener("DOMContentLoaded", function () {
    const links = document.querySelectorAll('.redirect-link');
    const storageKey = "redirectingbar-selected";
    let selected = sessionStorage.getItem(storageKey);

    // 초기값: sessionStorage에 값이 없으면 학생 페이지를 주황색으로
    if (!selected) {
        const studentLink = document.querySelector('.redirect-link[data-link-key="student"]');
        if (studentLink) studentLink.style.color = carrotOrange;
    } else {
        // 저장된 값이 있으면 해당 링크만 주황색으로
        links.forEach(link => {
            if (link.dataset.linkKey === selected) {
                link.style.color = carrotOrange;
            }
        });
    }

    // 클릭 이벤트: 클릭한 링크를 sessionStorage에 저장하고 색상 변경
    links.forEach(link => {
        link.addEventListener('click', function () {
            sessionStorage.setItem(storageKey, link.dataset.linkKey);
            // 모든 링크 색상 초기화
            links.forEach(l => l.style.color = "");
            // 클릭한 링크만 주황색
            link.style.color = carrotOrange;
        });
    });
});

