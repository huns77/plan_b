window.addEventListener("DOMContentLoaded", () => {
    // 자동 로그인 대응
    // const aLogout = document.getElementById("aLogout");
    // aLogout.addEventListener("click", () => {
    //     adminLogout();
    // });

    adminSessionCheck();
});

function adminSessionCheck() {
    fetch("/api/portal/auth/adminSessionCheck")
        .then(res => res.json())
        .then(data => {
            const {login} = data;

            if (!login) {
                location.href = "/portal/adminLoginPage?center=residence&autoId=A202504001&autoPw=11111111";
            }
        });
}

function adminLogout() {
    fetch("/api/portal/auth/adminLogout", {
        method: "post"
    })
        .then(res => res.json())
        .then(data => {
            adminSessionCheck();
        });
}

function formatDate(timestamp) {
    if (!timestamp) {
        return "";
    }

    const date = new Date(timestamp);
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, "0");
    const day = String(date.getDate()).padStart(2, "0");

    return `${year}-${month}-${day}`;
}