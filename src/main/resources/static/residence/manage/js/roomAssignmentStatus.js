const urlParm = new URL(window.location.href).searchParams;
let currentPage = parseInt(urlParm.get("page") ?? "1");
let totalPages = 1;

function getSearchParams() {
    const studentName = document.getElementById("inputStudentName").value;
    const studentGender = document.getElementById("selectStudentGender").value;
    const studentBirth = document.getElementById("inputStudentBirth").value;
    const studentPhone = document.getElementById("inputStudentPhone").value;
    const scheduleYear = document.getElementById("selectScheduleYear").value;
    const scheduleTerm = document.getElementById("selectScheduleTerm").value;
    const scheduleId = document.getElementById("selectScheduleName").value;
    const buildingId = document.getElementById("selectBuildingName").value;
    const roomTypeId = document.getElementById("selectRoomType").value;

    return new URLSearchParams({
        studentName: studentName,
        studentGender: studentGender,
        studentBirth: studentBirth,
        studentPhone: studentPhone,
        scheduleYear: scheduleYear,
        scheduleTerm: scheduleTerm,
        scheduleId: scheduleId,
        buildingId: buildingId,
        roomTypeId: roomTypeId,
        page: currentPage
    });
}

function fetchAndRenderAssignments() {
    const params = getSearchParams();

    fetch(`/api/residence/manage/roomAssignments?${params}`, {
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
        renderAssignments(json.result.items);
        renderPagination();
    }).catch(error => {
        console.log(error);
    });
}

function renderAssignments(assignmentList) {
    const tbody = document.querySelector("#tableApplications tbody");
    const templateRow = document.querySelector("#template .trAssignment");
    tbody.innerHTML = "";

    if (assignmentList.length === 0) {
        const tr = document.querySelector("#template .trNoData").cloneNode(true);
        const colspan = templateRow.children.length;

        tr.querySelector(".tdText").setAttribute("colspan", colspan);
        tr.querySelector(".tdText").textContent = "데이터가 없습니다.";

        tbody.appendChild(tr);
    } else {
        assignmentList.forEach(item => {
            const tr = templateRow.cloneNode(true);

            tr.querySelector(".tdAssignmentId").textContent = item.id;
            tr.querySelector(".tdStudentName").textContent = item.studentName;
            tr.querySelector(".tdStudentGender").textContent = item.studentGender;
            tr.querySelector(".tdStudentBirth").textContent = item.studentBirth;
            tr.querySelector(".tdStudentPhone").textContent = item.studentPhone;
            tr.querySelector(".tdScheduleYear").textContent = item.scheduleYear;
            tr.querySelector(".tdScheduleTerm").textContent = item.scheduleTerm;
            tr.querySelector(".tdScheduleName").textContent = item.scheduleName;
            tr.querySelector(".tdBuildingName").textContent = item.buildingName;
            tr.querySelector(".tdRoomNumber").textContent = item.roomNumber;
            tr.querySelector(".tdRoomTypeName").textContent = item.roomTypeName;
            tr.querySelector(".tdCreatedAt").textContent = item.createdAt ? formatDate(item.createdAt) : "-";

            tbody.appendChild(tr);
        });
    }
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
            fetchAndRenderAssignments();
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
            fetchAndRenderAssignments();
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
            fetchAndRenderAssignments();
        });
    }
    paginationContainer.appendChild(nextLi);
}

window.addEventListener("DOMContentLoaded", () => {
    fetchAndRenderAssignments();

    document.addEventListener("change", (e) => {
        if (e.target.matches("#selectStudentGender, #selectScheduleYear, #selectScheduleTerm, #selectScheduleName, #selectBuildingName, #selectRoomType")) {
            currentPage = 1;
            fetchAndRenderAssignments();
        }
    });

    document.addEventListener("input", (e) => {
        if (e.target.matches("#inputStudentName, #inputStudentBirth, #inputStudentPhone")) {
            currentPage = 1;
            fetchAndRenderAssignments();
        }
    });
});