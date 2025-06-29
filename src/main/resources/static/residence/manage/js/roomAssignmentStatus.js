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
        currentPage = Math.min(currentPage, totalPages);
        renderAssignments(json.result.items);
        renderPagination(fetchAndRenderAssignments);
    }).catch(error => {
        alert(error.message);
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