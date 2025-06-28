const urlParm = new URL(window.location.href).searchParams;
let currentPage = parseInt(urlParm.get("page") ?? "1");
let totalPages = 1;

function getSearchParams() {
    const year = document.getElementById("selectYear").value;
    const term = document.getElementById("selectTerm").value;
    const scheduleId = document.getElementById("selectSchedule").value;
    const roomTypeId = document.getElementById("selectRoomType").value;
    const status = document.getElementById("selectStatus").value;
    const studentName = document.getElementById("inputStudentName").value;
    const gender = document.getElementById("selectGender").value;
    const phone = document.getElementById("inputPhone").value;
    const birth = document.getElementById("inputBirth").value;

    return new URLSearchParams({
        year: year,
        term: term,
        scheduleId: scheduleId,
        roomTypeId: roomTypeId,
        status: status,
        studentName: studentName,
        gender: gender,
        phone: phone,
        birth: birth,
        page: currentPage
    });
}

function fetchAndRenderCancelApplications() {
    const params = getSearchParams();

    fetch(`/api/residence/manage/applicationCancels?${params}`, {
        method: "get"
    }).then(response => {
        if (!response.ok) {
            return response.json().then(error => {
                throw new Error(error);
            });
        }
        return response.json();
    }).then(json => {
        totalPages = Math.max(1, json.result.totalPages);
        renderCancelApplications(json.result.items);
        renderPagination();
    }).catch(error => {
        console.log(error);
    });
}

function renderCancelApplications(cancelApplicationList) {
    const tbody = document.querySelector("#tableApplicationCancel tbody");
    const templateRow = document.querySelector("#template .trApplicationCancel");
    tbody.innerHTML = "";

    if (cancelApplicationList.length === 0) {
        const tr = document.querySelector("#template .trNoData").cloneNode(true);
        const colspan = templateRow.children.length;

        tr.querySelector(".tdText").setAttribute("colspan", colspan);
        tr.querySelector(".tdText").textContent = "데이터가 없습니다.";

        tbody.appendChild(tr);
    } else {
        cancelApplicationList.forEach(item => {
            const tr = templateRow.cloneNode(true);

            const checkbox = tr.querySelector(".inputCheckbox");
            if (item.status === "승인") {
                checkbox.disabled = true;
            } else {
                checkbox.value = item.id;
            }

            tr.querySelector(".tdId").textContent = item.id;
            tr.querySelector(".tdStatus").textContent = item.status;
            switch (item.status) {
                case "승인":
                    tr.querySelector(".tdStatus").classList.add("text-primary");
                    break;
                case "대기":
                    tr.querySelector(".tdStatus").classList.add("text-secondary");
                    break;
            }
            tr.querySelector(".tdYear").textContent = item.year;
            tr.querySelector(".tdTerm").textContent = item.term;
            tr.querySelector(".tdScheduleName").textContent = item.scheduleName;
            tr.querySelector(".tdStudentName").textContent = item.studentName;
            tr.querySelector(".tdGender").textContent = item.gender;
            tr.querySelector(".tdRoomTypeName").textContent = item.roomTypeName;
            tr.querySelector(".tdPhone").textContent = item.phone;
            tr.querySelector(".tdBirth").textContent = item.birth;
            tr.querySelector(".tdCreatedAt").textContent = formatDate(item.createdAt);

            tbody.appendChild(tr);
        });

    }

    updateCheckAllCheckboxState();
}

function renderPagination() {
    const paginationContainer = document.getElementById("paginationContainer");
    const paginationTemplateLi = document.querySelector("#paginationTemplate .page-item");
    const paginationTemplateSpan = document.querySelector("#paginationTemplate .page-link-icon");
    paginationContainer.innerHTML = "";

    // Previous 버튼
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
            fetchAndRenderCancelApplications();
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

    // 페이지 번호 링크 생성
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
            fetchAndRenderCancelApplications();
        });
        paginationContainer.appendChild(li);
    }

    // Next 버튼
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
            fetchAndRenderCancelApplications();
        });
    }
    paginationContainer.appendChild(nextLi);
}

function updateCheckAllCheckboxState() {
    const checkAll = document.getElementById("inputCheckboxCheckAll");
    const checkboxes = document.querySelectorAll("#tableApplicationCancel .inputCheckbox:not(:disabled)");

    if (checkboxes.length === 0) {
        checkAll.checked = false;
        checkAll.indeterminate = false;
        return;
    }

    const allChecked = [...checkboxes].every(cb => cb.checked);
    const anyChecked = [...checkboxes].some(cb => cb.checked);

    checkAll.checked = allChecked;
    checkAll.indeterminate = anyChecked && !allChecked;
}

function processApplicationCancels(cancels) {
    fetch(`/api/residence/manage/applicationCancel`, {
        method: "put",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(cancels)
    }).then(response => {
        if (!response.ok) {
            return response.json().then(error => {
                throw new Error(error);
            });
        }
        return response.json();
    }).then(json => {
        fetchAndRenderCancelApplications();
    }).catch(error => {
        console.error(error);
    });
}

function setupEventListeners() {
    document.addEventListener("change", (e) => {
        if (e.target.matches("#selectYear, #selectTerm, #selectSchedule, #selectRoomType, #selectStatus, #selectGender")) {
            currentPage = 1;
            fetchAndRenderCancelApplications();
        }
    });

    document.addEventListener("input", (e) => {
        if (e.target.matches("#inputStudentName, #inputPhone, #inputBirth")) {
            currentPage = 1;
            fetchAndRenderCancelApplications();
        }
    });

    document.getElementById("buttonApplicationCancel").addEventListener("click", () => {
        const cancelCheckboxes = document.querySelectorAll("#tableApplicationCancel .inputCheckbox:checked:not(:disabled)");
        const cancels = [...cancelCheckboxes].map(checkbox => {
            return {
                id: checkbox.value,
                status: "승인"
            };
        });

        if (cancels.length === 0) {
            alert("처리할 항목을 선택해주세요.");
            return;
        }

        if (!confirm("선택된 입사 취소 항목을 승인 처리하시겠습니까?")) {
            return;
        }

        processApplicationCancels(cancels);
    });

    document.getElementById("inputCheckboxCheckAll").addEventListener("change", (e) => {
        const checkboxes = document.querySelectorAll("#tableApplicationCancel .inputCheckbox:not(:disabled)");
        checkboxes.forEach(cb => cb.checked = e.target.checked);
        updateCheckAllCheckboxState();
    });

    document.querySelector("#tableApplicationCancel tbody").addEventListener("change", (e) => {
        if (e.target.classList.contains("inputCheckbox")) {
            updateCheckAllCheckboxState();
        }
    });
}

window.addEventListener("DOMContentLoaded", () => {
    fetchAndRenderCancelApplications();
    setupEventListeners();
});