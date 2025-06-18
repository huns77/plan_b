// 인터셉터 설정전 임시 스니펫
window.addEventListener("DOMContentLoaded", () => {
    fetch("/api/portal/auth/exRelationSessionCheck")
        .then(res => res.json())
        .then(data => {
            const {login} = data;

            if (!login) {
                location.href = "/job/career/company/companyLoginPage";
            }
        });
})