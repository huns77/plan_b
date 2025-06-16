// 인터셉터 설정전 임시 스니펫
// window.addEventListener("DOMContentLoaded", () => {
//     fetch("/api/portal/auth/adminSessionCheck")
//         .then(res => res.json())
//         .then(data => {
//             const {login} = data;
//
//             if (!login) {
//                 location.href = "/portal/adminLoginPage";
//             }
//         });
// });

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