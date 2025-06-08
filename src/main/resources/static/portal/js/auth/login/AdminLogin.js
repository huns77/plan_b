window.addEventListener("DOMContentLoaded", () => {
    adminLoginAction();
});

const adminLoginAction = function () {
    document.getElementById('adminLogin').onsubmit = (event) => {
        event.preventDefault(); // 기본 submit 막기

        const adminLoginRequest = {
            administrationNo: document.getElementById('adminIdInput').value,
            password: document.getElementById('adminPasswordInput').value,
        };

        fetch(`/api/portal/auth/adminLoginProcess`, {
            method: 'post',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(adminLoginRequest)
        }).then(response => response.json())
            .then(json => {
                // 처리
                const loginError = document.getElementById('loginError');
                if (json['result'] === false) {
                    loginError.classList.remove('d-none');
                } else {
                    console.log(json['result']['center']);

                    if (json['result']['center'] === 'job') {
                        location.href = `/admin/job`;
                    } else if (json['result']['center'] === 'barrierFree') {
                        location.href = `/admin/barrierFree`;
                    } else if (json['result']['center'] === 'internship') {
                        location.href = `/admin/internship`;
                    } else if (json['result']['center'] === 'residence') {
                        location.href = `/admin/residence`;
                    } else if (json['result']['center'] === 'lifeEdu') {
                        location.href = `/admin/lifeEdu`;
                    }

                }
            });
    }
};