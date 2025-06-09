window.addEventListener("DOMContentLoaded", () => {
    professorSessionCheck();
});

const professorSessionCheck = function () {

    fetch('/api/portal/auth/profSessionCheck', {
        method: 'GET',
        credentials: 'include' // 세션 쿠키 반드시 포함!
    })
        .then(response => response.json())
        .then(json => {
            if (json['login']) {
                document.getElementById('professorLoginBtn').classList.add('d-none');
                document.getElementById('professorLogoutBtn').classList.remove('d-none');
            } else {
                document.getElementById('professorLoginBtn').classList.remove('d-none');
                document.getElementById('professorLogoutBtn').classList.add('d-none');
            }
        });
};