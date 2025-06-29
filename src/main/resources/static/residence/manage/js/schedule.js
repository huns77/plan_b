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
        currentPage = Math.min(currentPage, totalPages);
        renderSchedules(json.result.items);
        renderPagination(fetchAndRenderSchedules);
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

    const safeFocus = (input) => {
        const fp = input._flatpickr;
        if (fp && fp.altInput) {
            fp.altInput.focus();
        } else {
            input.focus();
        }
    };

    if (inputYear.value.trim() === "") {
        alert("운영년도를 입력하세요.");
        safeFocus(inputYear);
        return false;
    }
    const year = parseInt(inputYear.value);
    if (isNaN(year) || year < 1900 || year > 2100) {
        alert("운영년도는 1900년에서 2100년 사이의 숫자여야 합니다.");
        safeFocus(inputYear);
        return false;
    }

    if (inputName.value.trim() === "") {
        alert("일정명칭을 입력하세요.");
        safeFocus(inputName);
        return false;
    }

    const validateDatePair = (startField, endField, fieldName) => {
        if (startField.value.trim() === "") {
            alert(`${fieldName} 시작일을 선택하세요.`);
            safeFocus(startField);
            return false;
        }
        if (endField.value.trim() === "") {
            alert(`${fieldName} 종료일을 선택하세요.`);
            safeFocus(endField);
            return false;
        }
        const startDate = new Date(startField.value);
        const endDate = new Date(endField.value);
        if (startDate > endDate) {
            alert(`${fieldName} 시작일은 종료일보다 빠르거나 같아야 합니다.`);
            safeFocus(startField);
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
        currentPage = 1;
        fetchAndRenderSchedules();
    } catch (error) {
        alert(error.message);
    }
}

window.addEventListener("DOMContentLoaded", () => {
    const datePairs = [
        ["inputApplicationStartDate", "inputApplicationEndDate"],
        ["inputCancelStayStartDate", "inputCancelStayEndDate"],
        ["inputApplicationResultStartDate", "inputApplicationResultEndDate"],
        ["inputAssignmentResultStartDate", "inputAssignmentResultEndDate"],
        ["inputStayStartDate", "inputStayEndDate"]
    ];

    datePairs.forEach(([startId, endId], index, array) => {
        const startInput = document.getElementById(startId);
        const endInput = document.getElementById(endId);

        const endPicker = flatpickr(endInput, {
            enableTime: true,
            dateFormat: "Y-m-d\\TH:i:S",
            altInput: true,
            altFormat: "Y년 n월 j일 H시 i분",
            locale: "ko",
            onChange: function (selectedDates, dateStr, instance) {
                if (selectedDates.length > 0) {
                    instance.close(); // 현재 종료일 달력 닫기

                    // 다음 시작일 열기
                    if (index < array.length - 1) { // 현재가 마지막 쌍이 아니라면
                        const nextStartInput = document.getElementById(array[index + 1][0]);
                        if (nextStartInput && nextStartInput._flatpickr) {
                            nextStartInput._flatpickr.open();
                        }
                    }
                }
            }
        });

        const startPicker = flatpickr(startInput, {
            enableTime: true,
            dateFormat: "Y-m-d\\TH:i:S",
            altInput: true,
            altFormat: "Y년 n월 j일 H시 i분",
            locale: "ko",
            onChange: function (selectedDates, dateStr, instance) {
                if (selectedDates.length > 0) {
                    endPicker.set("minDate", selectedDates[0]);  // 종료일 최소값 제한
                    instance.close(); // 시작일 선택 후 자동으로 달력 닫기

                    // 종료일 입력창에 focus 및 달력 열기
                    if (endPicker.altInput) endPicker.altInput.focus();
                    else endPicker.input.focus();
                    endPicker.open();
                }
            }
        });

        // 원래 input 요소에 flatpickr 인스턴스 붙여놓기 (기존 코드 호환)
        startInput._flatpickr = startPicker;
        endInput._flatpickr = endPicker;
    });

    fetchAndRenderSchedules();

    document.getElementById("buttonDeleteSchedule").addEventListener("click", deleteSchedules);
    document.getElementById("buttonSaveSchedule").addEventListener("click", saveSchedule);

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