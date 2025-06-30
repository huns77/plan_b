window.addEventListener('load', function () {
    const path = window.location.pathname;

    document.querySelectorAll('.side-menu a').forEach(link => {
        const href = link.getAttribute('href');

        // 평생 교육원 소개는 정확히 이 두 경로에만 해당
        if (
            href === '/hospital' &&
            (path === '/hospital' || path === '/hospital')
        ) {
            link.style.setProperty('color', '#3495ac', 'important');
        }

        // 다른 메뉴는 prefix가 같을 때 적용
        else if (href !== '/hospital' && path.startsWith(href)) {
            link.style.setProperty('color', '#3495ac', 'important');
        }
    });
});
