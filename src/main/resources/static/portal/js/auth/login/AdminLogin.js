window.addEventListener("DOMContentLoaded", () => {
    adminLoginAction();
    tryAutoLoginAdmin();
});

function adminLoginAction() {
    const form = document.getElementById('adminLogin');
    form.onsubmit = event => {
        event.preventDefault();
        const payload = {
            administrationNo: document.getElementById('adminIdInput').value,
            password:         document.getElementById('adminPasswordInput').value,
        };
        fetch(`/api/portal/auth/adminLoginProcess`, {
            method: 'post',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(payload)
        })
            .then(res => res.json())
            .then(json => {
                if (!json.result) {
                    document.getElementById('loginError').classList.remove('d-none');
                } else {
                    // 파라미터 읽기
                    const params    = new URLSearchParams(window.location.search);
                    const center    = params.get('center')    || json.result.center;
                    const redirect  = params.get('redirectUrl') || `/admin/${center}`;
                    window.location.href = redirect;
                }
            });
    };
}

function tryAutoLoginAdmin() {
    const params = new URLSearchParams(window.location.search);
    const autoId = params.get('autoId');
    const autoPw = params.get('autoPw');
    if (autoId && autoPw) {
        document.getElementById('adminIdInput').value       = autoId;
        document.getElementById('adminPasswordInput').value = autoPw;
        document.getElementById('adminLogin')
            .dispatchEvent(new Event('submit', { bubbles:true, cancelable:true }));
    }
}
