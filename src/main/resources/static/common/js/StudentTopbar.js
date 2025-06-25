window.addEventListener("DOMContentLoaded", () => {
    // portalBtnAction();
    studentSessionCheck();
});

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

