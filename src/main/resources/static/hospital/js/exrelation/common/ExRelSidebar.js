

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