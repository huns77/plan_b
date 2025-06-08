window.addEventListener("DOMContentLoaded", () => {
    studentPortalSessionCheck();
});


const studentPortalSessionCheck = function () {

    fetch('/api/portal/auth/studentSessionCheck', {
        method: 'GET',
        credentials: 'include' // 세션 쿠키 반드시 포함!
    })
        .then(response => response.json())
        .then(json => {
            if (json['login']) {
                document.getElementById('colUnivNameAndStudentName').innerText = json['studentDto']['name'];

                document.getElementById('studentLoginBtn').classList.add('d-none');
                document.getElementById('studentLogoutBtn').classList.remove('d-none');
            } else {
                document.getElementById('colUnivNameAndStudentName').innerText = '대학 이름';

                document.getElementById('studentLoginBtn').classList.remove('d-none');
                document.getElementById('studentLogoutBtn').classList.add('d-none');
            }
        });
};