window.addEventListener("DOMContentLoaded", () => {
    profLoginAction();
    tryAutoLoginProf();
});

function profLoginAction() {
    const form = document.getElementById('profLogin');
    form.onsubmit = event => {
        event.preventDefault();
        const payload = {
            professorNo: document.getElementById('profIdInput').value,
            password:    document.getElementById('profPasswordInput').value,
        };
        fetch(`/api/portal/auth/profLoginProcess`, {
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
                    const redirect = params.get('redirectUrl')|| `/prof/${center}`;
                    window.location.href = redirect;
                }
            });
    };
}

function tryAutoLoginProf() {
    const params = new URLSearchParams(window.location.search);
    const autoId = params.get('autoId');
    const autoPw = params.get('autoPw');
    if (autoId && autoPw) {
        document.getElementById('profIdInput').value       = autoId;
        document.getElementById('profPasswordInput').value = autoPw;
        document.getElementById('profLogin')
            .dispatchEvent(new Event('submit', { bubbles:true, cancelable:true }));
    }
}
