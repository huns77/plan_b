window.addEventListener("DOMContentLoaded", () => {
    professorLoginBtnAction();
    centerBtnAction();
    professorLogoutAction();
});


const professorLoginBtnAction = function () {
    const professorLoginBtn = document.getElementById('professorLoginBtn')
    professorLoginBtn.onclick = () => {
        // 현재 페이지 주소를 encodeURIComponent로 인코딩
        const redirectUrl = encodeURIComponent(window.location.pathname + window.location.search);
        location.href = `/portal/profLoginPage?redirectUrl=${redirectUrl}`;
    };
};


const centerMap = {
    colJob: 'job',
    colBarrierFree: 'barrierFree',
    colInternship: 'internship',
    colResidence: 'residence',
    colLifeEdu: 'lifeEdu'
};

const centerBtnAction = function () {
    Object.entries(centerMap).forEach(([id, center]) => {
        const DOM = document.getElementById(id);
        if (DOM) DOM.onclick = () => goToCenter(center);
    });
};

function goToCenter(center) {
    window.location.href = `/prof/${center}`;
}


const professorLogoutAction = function () {
    const professorLogoutBtn = document.getElementById('professorLogoutBtn');
    professorLogoutBtn.onclick = () => {

        // location.href = '/api/portal/auth/professorLogout'; // GET 방식 권장
        fetch('/api/portal/auth/professorLogout', {
            method: 'get',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'
            }
        })
            .then(response => response.json())
            .then(json => {
                professorSessionCheck();
            });
    };
};

