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
                throw new Error(error.message || "알 수 없는 서버 오류가 발생했습니다.");
            });
        }
        return response.json();
    }).then(json => {
        totalPages = Math.max(1, json.result.totalPages);
        currentPage = Math.min(currentPage, totalPages);
        renderCancelApplications(json.result.items);
        renderPagination(fetchAndRenderCancelApplications);
    }).catch(error => {
        alert(error.message);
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
                throw new Error(error.message || "알 수 없는 서버 오류가 발생했습니다.");
            });
        }
        return response.json();
    }).then(json => {
        alert("처리 되었습니다.");
        fetchAndRenderCancelApplications();
    }).catch(error => {
        alert(error.message);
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