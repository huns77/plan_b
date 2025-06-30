window.addEventListener("DOMContentLoaded", () => {
    sidebarController();
});



const sidebarMap = {
    main: '',
    home: '',
    treat: '/treat',
    reservation: '/reservation',
    billing: '/billing',
    registerReservation: '/reservationCheck'
};

const sidebarController = function () {
    Object.entries(sidebarMap).forEach(([id, page]) => {
        const DOM = document.getElementById(id);
        if (DOM) DOM.onclick = () => gotoPage(page);
    });
};

const gotoPage = function (page) {
    window.location.href = `/exRelation/hospital${page}`;
};