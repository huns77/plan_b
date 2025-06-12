window.addEventListener("DOMContentLoaded", () => {
    studentUnivBtnAction();

    studentLoginBtnAction();
    centerBtnAction();
    studentLogoutAction();
});


const studentLoginBtnAction = function () {
    const studentLoginBtn = document.getElementById('studentLoginBtn')
    studentLoginBtn.onclick = () => {
        // 현재 페이지 주소를 encodeURIComponent로 인코딩
        const redirectUrl = encodeURIComponent(window.location.pathname + window.location.search);
        location.href = `/portal/studentLoginPage?redirectUrl=${redirectUrl}`;
    };
};


const centerMap = {
    colJob: 'job',
    colBarrierFree: 'barrierFree',
    colInternship: 'internship',
    colResidence: 'residence',
    colLifeEdu: 'exRelation/lifeEduStudent'
};

const centerBtnAction = function () {
    Object.entries(centerMap).forEach(([id, center]) => {
        const DOM = document.getElementById(id);
        if (DOM) DOM.onclick = () => goToCenter(center);
    });
};

function goToCenter(center) {
    window.location.href = `/${center}`;
}



const studentLogoutAction = function () {
    const studentLogoutBtn = document.getElementById('studentLogoutBtn');
    studentLogoutBtn.onclick = () => {

        location.href = '/api/portal/auth/studentLogout'; // GET 방식 권장
        studentSessionCheck();
    };
};

const studentUnivBtnAction = function () {
    const univBtn = document.getElementById('univBtn');
    univBtn.onclick = () => {
        location.href = '/';
        studentSessionCheck();
    };

};

