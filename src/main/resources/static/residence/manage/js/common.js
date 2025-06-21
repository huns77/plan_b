window.addEventListener("DOMContentLoaded", () => {
    const aLogout = document.getElementById("aLogout");
    aLogout.addEventListener("click", () => {
        adminLogout();
    });

    adminSessionCheck();
});

function adminSessionCheck() {
    fetch("/api/portal/auth/adminSessionCheck")
        .then(res => res.json())
        .then(data => {
            const {login} = data;

            if (!login) {
                location.href = "/portal/adminLoginPage";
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
    const options = {
        year: "numeric",
        month: "2-digit",
        day: "2-digit"
    };

    return new Intl.DateTimeFormat("ko-KR", options).format(date);
}