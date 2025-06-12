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

const studentSessionCheck = function () {

    fetch('/api/portal/auth/studentSessionCheck', {
        method: 'GET',
        credentials: 'include' // 세션 쿠키 반드시 포함!
    })
        .then(response => response.json())
        .then(json => {
            if (json['login']) {
                document.getElementById('studentLoginBtn').classList.add('d-none');
                document.getElementById('studentLogoutBtn').classList.remove('d-none');
            } else {
                document.getElementById('studentLoginBtn').classList.remove('d-none');
                document.getElementById('studentLogoutBtn').classList.add('d-none');
            }
        });
};