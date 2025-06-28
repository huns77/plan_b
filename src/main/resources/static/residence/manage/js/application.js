const urlParm = new URL(window.location.href).searchParams;
let currentPage = parseInt(urlParm.get("page") ?? "1");
let totalPages = 1;

function getSearchParams() {
    const scheduleYear = document.getElementById("selectYear").value;
    const scheduleTerm = document.getElementById("selectTerm").value;
    const scheduleId = document.getElementById("selectSchedule").value;
    const roomTypeId = document.getElementById("selectRoomType").value;

    return new URLSearchParams({
        scheduleYear: scheduleYear,
        scheduleTerm: scheduleTerm,
        scheduleId: scheduleId,
        roomTypeId: roomTypeId,
        page: currentPage
    });
}

function fetchAndRenderApplications() {
    const params = getSearchParams();

    fetch(`/api/residence/manage/applications?${params}`, {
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
        renderApplications(json.result.items);
        renderPagination();
    }).catch(error => {
        console.log(error);
    });
}

function renderApplications(applicationList) {
    const tbody = document.querySelector("#tableApplications tbody");
    const templateRow = document.querySelector("#template .trApplication");
    tbody.innerHTML = "";

    if (applicationList.length === 0) {
        const tr = document.querySelector("#template .trNoData").cloneNode(true);
        const colspan = document.querySelector("#tableApplications thead tr").children.length;

        tr.querySelector(".tdText").setAttribute("colspan", colspan);
        tr.querySelector(".tdText").textContent = "데이터가 없습니다.";

        tbody.appendChild(tr);
    } else {
        applicationList.forEach(item => {
            const tr = templateRow.cloneNode(true);

            // 합격한 서류는 수정 불가능하게 처리
            const checkbox = tr.querySelector(".inputCheckbox");
            if (item.applicationPassed === "합격") {
                checkbox.disabled = true;
            } else {
                checkbox.value = item.id;
            }

            tr.querySelector(".tdId").innerText = item.id;
            tr.querySelector(".tdYear").innerText = item.scheduleYear;
            tr.querySelector(".tdTerm").innerText = item.scheduleTerm;
            tr.querySelector(".tdName").innerText = item.scheduleName;
            tr.querySelector(".tdRoomTypeName").innerText = item.roomTypeName;

            tr.querySelector(".tdApplicationStatus").innerText = item.applicationStatus;
            switch (item.applicationStatus) {
                case "서류확인":
                    tr.querySelector(".tdApplicationStatus").classList.add("text-primary");
                    break;
                case "서류부적합":
                    tr.querySelector(".tdApplicationStatus").classList.add("text-danger");
                    break;
                case "서류미확인":
                    tr.querySelector(".tdApplicationStatus").classList.add("text-secondary");
                    break;
            }

            tr.querySelector(".tdApplicationPassed").innerText = item.applicationPassed;
            switch (item.applicationPassed) {
                case "합격":
                    tr.querySelector(".tdApplicationPassed").classList.add("text-primary");
                    break;
                case "불합격":
                    tr.querySelector(".tdApplicationPassed").classList.add("text-danger");
                    break;
                case "신청":
                    tr.querySelector(".tdApplicationPassed").classList.add("text-secondary");
                    break;
            }

            tr.querySelector(".tdCreatedAt").innerText = item.createdAt ? formatDate(item.createdAt) : "-";

            tr.querySelector(".aShowApplication").addEventListener("click", () => {
                showModal(item.id);
            });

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
            fetchAndRenderApplications();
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
            fetchAndRenderApplications();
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
            fetchAndRenderApplications();
        });
    }
    paginationContainer.appendChild(nextLi);
}

function updateCheckAllCheckboxState() {
    const checkAll = document.getElementById("inputCheckboxCheckAll");
    const checkboxes = document.querySelectorAll("#tableApplications .inputCheckbox:not(:disabled)");

    if (checkboxes.length === 0) {
        checkAll.checked = false;
        checkAll.indeterminate = false;
        return;
    }

    const allChecked = [...checkboxes].every(cb => cb.checked);
    const anyChecked = [...checkboxes].some(cb => cb.checked);

    checkAll.checked = allChecked;
    checkAll.indeterminate = !allChecked && anyChecked;
}

function getApplication(id) {
    return fetch(`/api/residence/manage/application/${id}`, {
        method: "get"
    }).then(res => res.json())
        .then(json => json.result);
}

function showModal(id) {
    getApplication(id).then(data => {
        const applicationModal = document.getElementById("applicationModal");

        applicationModal.querySelector(".inputName").value = data.name;
        applicationModal.querySelector(".inputStudentNo").value = data.studentNo;
        applicationModal.querySelector(".inputMajorName").value = data.majorName;
        applicationModal.querySelector(".inputSubMajorName").value = data.subMajorName ?? "없음";
        applicationModal.querySelector(".inputGrade").value = data.grade;
        applicationModal.querySelector(".inputBirth").value = data.birth;
        applicationModal.querySelector(".inputGender").value = data.gender;
        applicationModal.querySelector(".inputEmail").value = data.email;
        applicationModal.querySelector(".inputPhone").value = data.phone;
        applicationModal.querySelector(".inputAddress").value = data.address;
        applicationModal.querySelector(".textareaRequirement").value = data.requirement;
        applicationModal.querySelector(".imgPhoto").src = `/uploadFiles/std/${data.studentNo}/${data.idPhotoLoc}`;

        const modalInstance = bootstrap.Modal.getOrCreateInstance("#applicationModal");
        modalInstance.show();
    });
}

async function editApplication(status) {
    const applications = document.querySelectorAll("#tableApplications .inputCheckbox:checked:not(:disabled)");
    const ids = [...applications].map(checkbox => checkbox.value);

    if (ids.length === 0) {
        alert("처리할 항목을 선택해주세요.");
        return;
    }

    const param = {
        applicationStatus: status
    };

    const editPromises = ids.map(id =>
        fetch(`/api/residence/manage/application/${id}`, {
            method: "put",
            headers: {"Content-Type": "application/json"},
            body: JSON.stringify(param)
        }).then(res => res.json())
    );

    await Promise.all(editPromises);

    fetchAndRenderApplications();
}

window.addEventListener("DOMContentLoaded", () => {
    fetchAndRenderApplications();

    document.addEventListener("change", (event) => {
        if (event.target.matches("#selectYear, #selectTerm, #selectSchedule, #selectRoomType")) {
            currentPage = 1;
            fetchAndRenderApplications();
        }
    });

    document.getElementById("buttonApplicationConfirmed").addEventListener("click", () => {
        editApplication("서류확인");
    });
    document.getElementById("buttonApplicationIneligible").addEventListener("click", () => {
        editApplication("서류부적합");
    });
    document.getElementById("buttonApplicationUnconfirmed").addEventListener("click", () => {
        editApplication("서류미확인");
    });

    const inputCheckboxCheckAll = document.getElementById("inputCheckboxCheckAll");
    inputCheckboxCheckAll.addEventListener("change", (e) => {
        const checkboxes = document.querySelectorAll("#tableApplications .inputCheckbox:not(:disabled)");
        checkboxes.forEach(cb => cb.checked = e.target.checked);
        updateCheckAllCheckboxState();
    });

    const tbodyApplications = document.querySelector("#tableApplications tbody");
    tbodyApplications.addEventListener("change", (event) => {
        if (event.target.classList.contains("inputCheckbox")) {
            updateCheckAllCheckboxState();
        }
    });
});