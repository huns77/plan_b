window.addEventListener("DOMContentLoaded", () => {
    exRelationLoginAction();
    tryAutoLoginExternal();
});

function exRelationLoginAction() {
    // ────────────────────────────────────────────────
    // 1) lifeEduStudent 로그인 페이지 자동 채우기
    const params = new URLSearchParams(window.location.search);
    const redirectParam = params.get('redirectUrl');
    if (redirectParam && redirectParam.startsWith('/exRelation/lifeEduStudent')) {
        // input 필드에 기본값 세팅
        document.getElementById('exRelationIdInput').value       = 'E202505001';
        document.getElementById('exRelationPasswordInput').value = '12312311';
    }
    // ────────────────────────────────────────────────

    const form = document.getElementById('exRelationLogin');
    form.onsubmit = event => {
        event.preventDefault();
        const payload = {
            accountName: document.getElementById('exRelationIdInput').value,
            password:    document.getElementById('exRelationPasswordInput').value,
        };
        fetch(`/api/portal/auth/exRelationLoginProcess`, {
            method:  'post',
            headers: { 'Content-Type':'application/json' },
            body:    JSON.stringify(payload)
        })
            .then(res => res.json())
            .then(json => {
                if (!json.result) {
                    document.getElementById('loginError').classList.remove('d-none');
                    return;
                }

                // 우선 redirectUrl
                if (redirectParam) {
                    window.location.href = redirectParam;
                    return;
                }

                // 기존 center/role 로직
                const center = params.get('center') || json.result.center;
                const role   = params.get('role');
                let redirect;
                if (center === 'exRelation/lifeEduStudent' && !role) {
                    redirect = '/';
                } else {
                    redirect = `/exRelation/${center}` + (role === 'lecturer' ? '/instructor' : '');
                }
                window.location.href = redirect;
            });
    };
}

function tryAutoLoginExternal() {
    const params = new URLSearchParams(window.location.search);
    const autoId = params.get('autoId');
    const autoPw = params.get('autoPw');
    if (autoId && autoPw) {
        document.getElementById('exRelationIdInput').value       = autoId;
        document.getElementById('exRelationPasswordInput').value = autoPw;
        document.getElementById('exRelationLogin')
            .dispatchEvent(new Event('submit', { bubbles:true, cancelable:true }));
    }
}
