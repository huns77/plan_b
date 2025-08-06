// StudentLogin.js
window.addEventListener("DOMContentLoaded", () => {
    kakaoLoginAction();
    studentLoginAction();

    // [학생 자동 로그인 활성화/비활성화 제어 부분 시작]
    //
    // **학생 자동 로그인 비활성화 (현재 설정):**
    // 아래 줄을 주석 처리하여 자동 로그인 함수 호출을 막습니다.
    // tryAutoLoginStudent(); // 이 줄이 주석 처리되면 자동 로그인 비활성화
    //
    // **학생 자동 로그인 활성화 시:**
    // 위에 있는 주석을 제거하여 자동 로그인 함수를 호출합니다.
    // tryAutoLoginStudent(); // 이 줄의 주석을 제거하면 자동 로그인 활성화
    //
    // [학생 자동 로그인 활성화/비활성화 제어 부분 끝]
});


// const kakaoLogin = function () {
//     const studentKakaoLoginBtn = document.getElementById('studentKakaoLoginBtn');
//     console.log(studentKakaoLoginBtn);
//     studentKakaoLoginBtn.onclick = () => {
//         studentKakaoLoginAction();
//     };
// };

const studentKakaoLoginAction = function () {
    // location.href = `https://kauth.kakao.com/oauth/authorize?response_type=code&client_id=${APIKEY}&redirect_uri=${REDIRECT_URI}`;
    location.href = `/api/portal/auth/kakao/redirect`;
};


function studentLoginAction() {
    const form = document.getElementById('studentLogin');
    form.onsubmit = event => {
        event.preventDefault();
        const payload = {
            // studentNo: document.getElementById('studentNoInput').value,
            // password:  document.getElementById('studentPasswordInput').value,
            studentNo: document.getElementById('studentIdInput').value,
            password:  document.getElementById('studentPasswordInput').value,
        };
        fetch(`/api/portal/auth/studentLoginProcess`, {
            method: 'post',
            headers:{ 'Content-Type':'application/json' },
            body: JSON.stringify(payload)
        })
            .then(res => res.json())
            .then(json => {
                if (!json.result) {
                    document.getElementById('loginError').classList.remove('d-none');
                } else {
                    const params   = new URLSearchParams(window.location.search);
                    const redirect = params.get('redirectUrl') || '/';
                    window.location.href = redirect;
                }
            });
    };
}

function tryAutoLoginStudent() {
    const params = new URLSearchParams(window.location.search);
    const autoId = params.get('autoId');
    const autoPw = params.get('autoPw');
    if (autoId && autoPw) {
        document.getElementById('studentNoInput').value       = autoId;
        document.getElementById('studentPasswordInput').value = autoPw;
        document.getElementById('studentLogin')
            .dispatchEvent(new Event('submit', { bubbles:true, cancelable:true }));
    }
}


// ① 카카오 로그인 버튼 누르면 OAuth 시작
function kakaoLoginAction() {
    document.getElementById('studentKakaoLoginBtn')
        .addEventListener('click', () => {
            // 카카오 로그인용 리다이렉트 엔드포인트
            location.href = '/api/portal/auth/kakao/login';
        });
}