const urlParm = new URL(window.location.href).searchParams;
let currentPage = parseInt(urlParm.get("page") ?? "1");
let totalPages = 1;

function fetchAndRenderSchedules() {
    const params = new URLSearchParams({
        page: currentPage
    }).toString();

    fetch(`/api/residence/manage/schedules?${params}`, {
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
        renderSchedules(json.result.items);
        renderPagination();
    }).catch(error => {
        alert(error.message);
    });
}

function renderSchedules(list) {
    const tbody = document.querySelector("#tableScheduleList tbody");
    const templateScheduleRow = document.querySelector("#template .trSchedule");
    const templateNoDataRow = document.querySelector("#template .trNoData");
    tbody.innerHTML = "";

    if (list.length === 0) {
        const tr = templateNoDataRow.cloneNode(true);
        const colspan = templateScheduleRow.children.length;

        tr.querySelector(".tdText").setAttribute("colspan", colspan);
        tr.querySelector(".tdText").textContent = "데이터가 없습니다.";

        tbody.appendChild(tr);
    } else {
        list.forEach(schedule => {
            const tr = templateScheduleRow.cloneNode(true);

            // 모집정보가 등록된 일정은 수정 불가능하게 처리
            const checkbox = tr.querySelector(".inputCheckboxSchedule");
            if (schedule.hasInfo === "Y") {
                checkbox.disabled = true;
            } else {
                checkbox.value = schedule.id;
            }

            tr.querySelector(".tdYear").innerText = schedule.year;
            tr.querySelector(".tdTerm").innerText = schedule.term;
            tr.querySelector(".tdName").innerText = schedule.name;
            tr.querySelector(".tdApplicationDate").innerText = `${formatDate(schedule.applicationStartDate)} ~ ${formatDate(schedule.applicationEndDate)}`;
            tr.querySelector(".tdCancelDate").innerText = `${formatDate(schedule.cancelStayStartDate)} ~ ${formatDate(schedule.cancelStayEndDate)}`;
            tr.querySelector(".tdApplicationResultDate").innerText = `${formatDate(schedule.applicationResultStartDate)} ~ ${formatDate(schedule.applicationResultEndDate)}`;
            tr.querySelector(".tdAssignmentResultDate").innerText = `${formatDate(schedule.assignmentResultStartDate)} ~ ${formatDate(schedule.assignmentResultEndDate)}`;
            tr.querySelector(".tdStayDate").innerText = `${formatDate(schedule.stayStartDate)} ~ ${formatDate(schedule.stayEndDate)}`;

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
            fetchAndRenderSchedules();
        });
    }
    paginationContainer.appendChild(prevLi);

    const maxPagesToShow = 5;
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
            fetchAndRenderSchedules();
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
            fetchAndRenderSchedules();
        });
    }
    paginationContainer.appendChild(nextLi);
}

function updateCheckAllCheckboxState() {
    const inputCheckboxCheckAll = document.getElementById("inputCheckboxCheckAll");
    const checkboxes = document.querySelectorAll("#tableScheduleList .inputCheckboxSchedule:not(:disabled)");

    if (checkboxes.length === 0) {
        inputCheckboxCheckAll.checked = false;
        inputCheckboxCheckAll.indeterminate = false;
        return;
    }

    const allChecked = [...checkboxes].every(cb => cb.checked);
    const anyChecked = [...checkboxes].some(cb => cb.checked);

    inputCheckboxCheckAll.checked = allChecked;
    inputCheckboxCheckAll.indeterminate = anyChecked && !allChecked;
}


function validateScheduleForm() {
    const inputYear = document.getElementById("inputYear");
    const inputName = document.getElementById("inputName");
    const inputApplicationStartDate = document.getElementById("inputApplicationStartDate");
    const inputApplicationEndDate = document.getElementById("inputApplicationEndDate");
    const inputCancelStayStartDate = document.getElementById("inputCancelStayStartDate");
    const inputCancelStayEndDate = document.getElementById("inputCancelStayEndDate");
    const inputApplicationResultStartDate = document.getElementById("inputApplicationResultStartDate");
    const inputApplicationResultEndDate = document.getElementById("inputApplicationResultEndDate");
    const inputAssignmentResultStartDate = document.getElementById("inputAssignmentResultStartDate");
    const inputAssignmentResultEndDate = document.getElementById("inputAssignmentResultEndDate");
    const inputStayStartDate = document.getElementById("inputStayStartDate");
    const inputStayEndDate = document.getElementById("inputStayEndDate");

    if (inputYear.value.trim() === "") {
        alert("운영년도를 입력하세요.");
        inputYear.focus();
        return false;
    }
    const year = parseInt(inputYear.value);
    if (isNaN(year) || year < 1900 || year > 2100) {
        alert("운영년도는 1900년에서 2100년 사이의 숫자여야 합니다.");
        inputYear.focus();
        return false;
    }

    if (inputName.value.trim() === "") {
        alert("일정명칭을 입력하세요.");
        inputName.focus();
        return false;
    }

    const validateDatePair = (startField, endField, fieldName) => {
        if (startField.value.trim() === "") {
            alert(`${fieldName} 시작일을 선택하세요.`);
            startField.focus();
            return false;
        }
        if (endField.value.trim() === "") {
            alert(`${fieldName} 종료일을 선택하세요.`);
            endField.focus();
            return false;
        }
        const startDate = new Date(startField.value);
        const endDate = new Date(endField.value);
        if (startDate > endDate) {
            alert(`${fieldName} 시작일은 종료일보다 빠르거나 같아야 합니다.`);
            startField.focus();
            return false;
        }
        return true;
    };

    if (!validateDatePair(inputApplicationStartDate, inputApplicationEndDate, "입사신청기간")) {
        return false;
    }
    if (!validateDatePair(inputCancelStayStartDate, inputCancelStayEndDate, "입사취소신청기간")) {
        return false;
    }
    if (!validateDatePair(inputApplicationResultStartDate, inputApplicationResultEndDate, "선발결과조회기간")) {
        return false;
    }
    if (!validateDatePair(inputAssignmentResultStartDate, inputAssignmentResultEndDate, "호실배정결과조회기간")) {
        return false;
    }
    if (!validateDatePair(inputStayStartDate, inputStayEndDate, "거주기간")) {
        return false;
    }

    return true;
}

function saveSchedule() {
    if (!validateScheduleForm()) {
        return;
    }

    if (!confirm("정말로 등록하시겠습니까?")) {
        return;
    }

    const inputYear = document.getElementById("inputYear");
    const selectTerm = document.getElementById("selectTerm");
    const inputName = document.getElementById("inputName");
    const inputApplicationStartDate = document.getElementById("inputApplicationStartDate");
    const inputApplicationEndDate = document.getElementById("inputApplicationEndDate");
    const inputCancelStayStartDate = document.getElementById("inputCancelStayStartDate");
    const inputCancelStayEndDate = document.getElementById("inputCancelStayEndDate");
    const inputApplicationResultStartDate = document.getElementById("inputApplicationResultStartDate");
    const inputApplicationResultEndDate = document.getElementById("inputApplicationResultEndDate");
    const inputAssignmentResultStartDate = document.getElementById("inputAssignmentResultStartDate");
    const inputAssignmentResultEndDate = document.getElementById("inputAssignmentResultEndDate");
    const inputStayStartDate = document.getElementById("inputStayStartDate");
    const inputStayEndDate = document.getElementById("inputStayEndDate");

    const param = {
        year: inputYear.value,
        term: selectTerm.value,
        name: inputName.value,
        applicationStartDate: inputApplicationStartDate.value,
        applicationEndDate: inputApplicationEndDate.value,
        cancelStayStartDate: inputCancelStayStartDate.value,
        cancelStayEndDate: inputCancelStayEndDate.value,
        applicationResultStartDate: inputApplicationResultStartDate.value,
        applicationResultEndDate: inputApplicationResultEndDate.value,
        assignmentResultStartDate: inputAssignmentResultStartDate.value,
        assignmentResultEndDate: inputAssignmentResultEndDate.value,
        stayStartDate: inputStayStartDate.value,
        stayEndDate: inputStayEndDate.value
    };

    fetch("/api/residence/manage/schedule", {
        method: "post",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(param)
    }).then((res) => {
        if (!res.ok) { // 서버 응답이 OK가 아닐 경우 에러 처리
            return res.json().then(error => {
                throw new Error(error.message || "알 수 없는 서버 오류가 발생했습니다.");
            });
        }
        return res.json();
    })
        .then((json) => {
            fetchAndRenderSchedules();

            inputYear.value = "";
            selectTerm.selectedIndex = 0;
            inputName.value = "";
            inputApplicationStartDate._flatpickr.clear();
            inputApplicationEndDate._flatpickr.clear();
            inputCancelStayStartDate._flatpickr.clear();
            inputCancelStayEndDate._flatpickr.clear();
            inputApplicationResultStartDate._flatpickr.clear();
            inputApplicationResultEndDate._flatpickr.clear();
            inputAssignmentResultStartDate._flatpickr.clear();
            inputAssignmentResultEndDate._flatpickr.clear();
            inputStayStartDate._flatpickr.clear();
            inputStayEndDate._flatpickr.clear();

            alert("일정이 등록되었습니다.");
        })
        .catch(error => {
            alert(error.message);
        });
}

// TODO: 비동기에서 동기로 변경해야함 (네트워크 이슈)
async function deleteSchedules() {
    const schedules = document.querySelectorAll("#tableScheduleList .inputCheckboxSchedule:checked:not(:disabled)");
    const scheduleIds = [...schedules].map(checkbox => checkbox.value);

    if (scheduleIds.length === 0) {
        alert("삭제할 일정을 하나 이상 선택해주세요.");
        return;
    }

    if (!confirm("선택된 일정을 정말로 삭제하시겠습니까?")) {
        return;
    }

    const deletePromises = scheduleIds.map(id =>
        fetch(`/api/residence/manage/schedule/${id}`, {
            method: "delete"
        }).then(res => {
            if (!res.ok) {
                return res.json().then(error => {
                    throw new Error(error.message || `ID ${id} 일정 삭제 중 알 수 없는 오류 발생`);
                });
            }
            return res.json();
        })
    );

    try {
        await Promise.all(deletePromises);
        alert("선택된 일정이 삭제되었습니다.");
        fetchAndRenderSchedules();
    } catch (error) {
        alert(error.message);
    }
}

window.addEventListener("DOMContentLoaded", () => {
    flatpickr(".flatpickr-datetime", {
        enableTime: true,
        dateFormat: "Y-m-d\\TH:i:S",
        altInput: true,
        altFormat: "Y년 n월 j일 H시 i분",
        locale: "ko"
    });

    fetchAndRenderSchedules();

    const buttonDeleteSchedule = document.getElementById("buttonDeleteSchedule");
    buttonDeleteSchedule.addEventListener("click", () => {
        deleteSchedules();
    });

    const buttonSaveSchedule = document.getElementById("buttonSaveSchedule");
    buttonSaveSchedule.addEventListener("click", () => {
        saveSchedule();
    });

    const inputCheckboxCheckAll = document.getElementById("inputCheckboxCheckAll");
    inputCheckboxCheckAll.addEventListener("change", (e) => {
        const checkboxes = document.querySelectorAll("#tableScheduleList .inputCheckboxSchedule:not(:disabled)");
        checkboxes.forEach(cb => cb.checked = e.target.checked);
        updateCheckAllCheckboxState();
    });

    const tbodyScheduleList = document.querySelector("#tableScheduleList tbody");
    tbodyScheduleList.addEventListener("change", (event) => {
        if (event.target.classList.contains("inputCheckboxSchedule")) {
            updateCheckAllCheckboxState();
        }
    });
});