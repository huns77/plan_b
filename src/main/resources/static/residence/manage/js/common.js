window.addEventListener("DOMContentLoaded", () => {
    // 자동 로그인 대응
    // const aLogout = document.getElementById("aLogout");
    // aLogout.addEventListener("click", () => {
    //     adminLogout();
    // });

    adminSessionCheck();
});

function adminSessionCheck() {
    fetch("/api/portal/auth/adminSessionCheck")
        .then(res => res.json())
        .then(data => {
            const {login} = data;

            if (!login) {
                location.href = "/portal/adminLoginPage?center=residence&autoId=A202504001&autoPw=11111111";
            }
        });
}

function adminLogout() {
    fetch("/api/portal/auth/adminLogout", {
        method: "post"
    })
        .then(res => res.json())
        .then(data => {
            adminSessionCheck();
        });
}

function formatDate(timestamp) {
    if (!timestamp) {
        return "";
    }

    const date = new Date(timestamp);
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, "0");
    const day = String(date.getDate()).padStart(2, "0");

    return `${year}-${month}-${day}`;
}

function renderPagination(callback) {
    const paginationContainer = document.getElementById("paginationContainer");
    const paginationTemplateLi = document.querySelector("#paginationTemplate .page-item");
    const paginationTemplateSpan = document.querySelector("#paginationTemplate .page-link-icon");
    paginationContainer.innerHTML = "";

    const prevLi = paginationTemplateLi.cloneNode(true);
    const prevLink = prevLi.querySelector(".page-link");
    const prevSpan = paginationTemplateSpan.cloneNode(true);
    prevSpan.textContent = "<";
    prevLink.appendChild(prevSpan);

    if (currentPage === 1) {
        prevLi.classList.add("disabled");
    } else {
        prevLi.classList.remove("disabled");
        prevLink.addEventListener("click", (e) => {
            e.preventDefault();
            currentPage--;
            callback();
        });
    }
    paginationContainer.appendChild(prevLi);

    // 페이지 번호 계산 (현재 페이지를 중심으로 최대 5개 표시)
    const maxPagesToShow = 5; // 표시할 최대 페이지 수
    let startPage;
    let endPage;

    // 총 페이지 수가 maxPagesToShow보다 작거나 같으면 모든 페이지를 표시
    if (totalPages <= maxPagesToShow) {
        startPage = 1;
        endPage = totalPages;
    } else {
        // 현재 페이지를 중심으로 maxPagesToShow 개수만큼 표시
        startPage = Math.max(1, currentPage - Math.floor(maxPagesToShow / 2));
        endPage = Math.min(totalPages, startPage + maxPagesToShow - 1);

        // endPage가 totalPages에 미치지 못하면 startPage 조정 (앞부분이 잘릴 경우)
        if (endPage - startPage + 1 < maxPagesToShow) {
            startPage = Math.max(1, totalPages - maxPagesToShow + 1);
        }
    }

    for (let i = startPage; i <= endPage; i++) {
        const li = paginationTemplateLi.cloneNode(true);
        const link = li.querySelector(".page-link");
        link.textContent = i;

        if (i === currentPage) {
            li.classList.add("active");
            link.setAttribute("aria-current", "page");
        } else {
            li.classList.remove("active");
        }

        link.addEventListener("click", (e) => {
            e.preventDefault();
            currentPage = i;
            callback();
        });
        paginationContainer.appendChild(li);
    }

    const nextLi = paginationTemplateLi.cloneNode(true);
    const nextLink = nextLi.querySelector(".page-link");
    const nextSpan = paginationTemplateSpan.cloneNode(true);
    nextSpan.textContent = ">";
    nextLink.appendChild(nextSpan);

    if (currentPage === totalPages) {
        nextLi.classList.add("disabled");
    } else {
        nextLi.classList.remove("disabled");
        nextLink.addEventListener("click", (e) => {
            e.preventDefault();
            currentPage++;
            callback();
        });
    }
    paginationContainer.appendChild(nextLi);
}