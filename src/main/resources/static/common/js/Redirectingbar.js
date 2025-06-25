window.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll('.actor-item a').forEach(link => {
        const type        = link.dataset.actorType;      // student, admin, prof, exRelation
        const center      = link.dataset.center || '';
        const role        = link.dataset.role   || '';    // 강사 등
        const autoId      = link.dataset.autoId || '';
        const autoPw      = link.dataset.autoPw || '';
        const redirectUrl = link.dataset.redirectUrl || '/';

        // 로그인 페이지 결정
        let loginPageUrl;
        switch (type) {
            case 'student':   loginPageUrl = '/portal/studentLoginPage';   break;
            case 'admin':     loginPageUrl = '/portal/adminLoginPage';     break;
            case 'prof':      loginPageUrl = '/portal/profLoginPage';      break;
            case 'exRelation':loginPageUrl = '/portal/exRelationLoginPage';break;
            default: return;
        }

        // 쿼리 파라미터 조립
        const params = new URLSearchParams();
        if (center)    params.append('center',    center);
        if (role)      params.append('role',      role);
        if (autoId)    params.append('autoId',    autoId);
        if (autoPw)    params.append('autoPw',    autoPw);
        params.append('redirectUrl', redirectUrl);

        link.href   = `${loginPageUrl}?${params.toString()}`;
        // link.target = '_blank';
    });
});
