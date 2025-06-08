window.addEventListener("DOMContentLoaded", () => {
    kakaoLogin();
    studentLoginAction();
});


const kakaoLogin = function () {
    const studentKakaoLoginBtn = document.getElementById('studentKakaoLoginBtn');
    console.log(studentKakaoLoginBtn);
    studentKakaoLoginBtn.onclick = () => {
        studentKakaoLoginAction();
    };
};

const studentKakaoLoginAction = function () {
    // location.href = `https://kauth.kakao.com/oauth/authorize?response_type=code&client_id=${APIKEY}&redirect_uri=${REDIRECT_URI}`;
    location.href = `/api/portal/auth/kakao/redirect`;
};


const studentLoginAction = function () {
    document.getElementById('studentLogin').onsubmit = (event) => {
        event.preventDefault(); // 기본 submit 막기

        const studentLoginRequest = {
            studentNo: document.getElementById('studentIdInput').value,
            password: document.getElementById('studentPasswordInput').value,
        };

        console.log(studentLoginRequest);

        fetch(`/api/portal/auth/studentLoginProcess`, {
            method: 'post',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(studentLoginRequest)
        }).then(res => res.json())
            .then(json => {
                const loginError = document.getElementById('loginError');
                if (json['result'] === false) {
                    loginError.classList.remove('d-none');
                } else {
                    // redirectUrl이 있으면 해당 주소로, 없으면 기본값
                    const params = new URLSearchParams(window.location.search);
                    location.href = params.get('redirectUrl') || '/portal/mainPage';
                }
            });
    }
};
