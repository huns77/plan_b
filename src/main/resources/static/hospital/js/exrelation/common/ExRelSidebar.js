// window.addEventListener("DOMContentLoaded", () => {
//     sidebarController();
// });
//
//
//
// const sidebarMap = {
//     main: '',
//     home: '',
//     treat: '/treat',
//     reservation: '/reservation',
//     billing: '/billing',
//     registerReservation: '/reservationCheck'
// };
//
// const sidebarController = function () {
//     Object.entries(sidebarMap).forEach(([id, page]) => {
//         const DOM = document.getElementById(id);
//         if (DOM) {
//             DOM.onclick = () => {
//                 gotoPage(page); // ← 페이지 이동만 처리
//             };
//         }
//     });
//
//     // 페이지 로딩 시 현재 URL 기반으로 active 설정
//     const currentPath = window.location.pathname;
//     const matchedEntry = Object.entries(sidebarMap).find(([, page]) => {
//         return currentPath.endsWith(page);
//     });
//     if (matchedEntry) {
//         activateSidebar(matchedEntry[0]);
//     }
// };
//
// const activateSidebar = function (id) {
//     document.querySelectorAll('.sidebar-item').forEach(el => el.classList.remove('active'));
//     const el = document.getElementById(id);
//     if (el) el.classList.add('active');
// };
//
// const gotoPage = function (page) {
//     window.location.href = `/exRelation/hospital${page}`;
// };


window.addEventListener("DOMContentLoaded", () => {
    const currentPath = window.location.pathname;

    document.querySelectorAll('.sidebar-item').forEach(a => {
        const href = a.getAttribute('href');

        if (!href) return;

        // 정확히 일치하는 경우만 active
        if (currentPath === href) {
            a.classList.add('active');
        }
    });
});