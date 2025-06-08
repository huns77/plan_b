window.addEventListener("DOMContentLoaded", () => {
    profLoginAction();
});



const profLoginAction = function () {
    document.getElementById('profLogin').onsubmit = (event) => {
        event.preventDefault(); // 기본 submit 막기

        const profLoginRequest = {
            professorNo: document.getElementById('profIdInput').value,
            password: document.getElementById('profPasswordInput').value,
        };

        fetch(`/api/portal/auth/profLoginProcess`, {
            method: 'post',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(profLoginRequest)
        }).then(response => response.json())
            .then(json => {
                // 처리
                const loginError = document.getElementById('loginError');
                if (json['result'] === false) {
                    loginError.classList.remove('d-none');
                } else {
                    // console.log(json['result']['center']);
                    location.href = `/prof/job`;
                    // if (json['result']['center'] === 'job') {
                    //     location.href = `/prof/job`;
                    // } else if (json['result']['center'] === 'barrierFree') {
                    //     location.href = `/prof/barrierFree`;
                    // } else if (json['result']['center'] === 'internship') {
                    //     location.href = `/prof/internship`;
                    // } else if (json['result']['center'] === 'residence') {
                    //     location.href = `/prof/residence`;
                    // } else if (json['result']['center'] === 'lifeEdu') {
                    //     location.href = `/prof/lifeEdu`;
                    // }

                }
            });
    }
};