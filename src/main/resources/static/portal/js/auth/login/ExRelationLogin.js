window.addEventListener("DOMContentLoaded", () => {
    exRelationLoginAction();
    tryAutoLoginExternal();
});

function exRelationLoginAction() {
    const form = document.getElementById('exRelationLogin');
    form.onsubmit = event => {
        event.preventDefault();
        const payload = {
            accountName: document.getElementById('exRelationIdInput').value,
            password:    document.getElementById('exRelationPasswordInput').value,
        };
        fetch(`/api/portal/auth/exRelationLoginProcess`, {
            method: 'post',
            headers:{ 'Content-Type':'application/json' },
            body: JSON.stringify(payload)
        })
            .then(res => res.json())
            .then(json => {
                if (!json.result) {
                    document.getElementById('loginError').classList.remove('d-none');
                } else {
                    const params   = new URLSearchParams(window.location.search);
                    const center   = params.get('center')    || json.result.center;
                    const role     = params.get('role');
                    const redirectParam = params.get('redirectUrl');
                    let redirect;
                    if (center === 'exRelation/lifeEduStudent' && !role) {
                        redirect = redirectParam || '/';
                    } else {
                        redirect = `/exRelation/${center}` + (role==='lecturer'?'/instructor':'');
                    }
                    window.location.href = redirect;
                }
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
