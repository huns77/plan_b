const urlParm = new URL(window.location.href).searchParams;
let currentPage = parseInt(urlParm.get("page") ?? "1");
let totalPages = 1;

function getSearchParams() {
    const year = document.getElementById("selectYear").value;
    const term = document.getElementById("selectTerm").value;
    const scheduleId = document.getElementById("selectSchedule").value;
    const roomTypeId = document.getElementById("selectRoomType").value;
    const paid = document.getElementById("selectPaid").value;
    const studentName = document.getElementById("inputStudentName").value;
    const gender = document.getElementById("selectGender").value;
    const phone = document.getElementById("inputPhone").value;
    const birth = document.getElementById("inputBirth").value;

    return new URLSearchParams({
        year: year,
        term: term,
        scheduleId: scheduleId,
        roomTypeId: roomTypeId,
        paid: paid,
        studentName: studentName,
        gender: gender,
        phone: phone,
        birth: birth,
        page: currentPage
    });
}

function fetchAndRenderPayments() {
    const params = getSearchParams();

    fetch(`/api/residence/manage/payments?${params}`, {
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
        renderPayments(json.result.items);
        renderPagination(fetchAndRenderPayments);
    }).catch(error => {
        alert(error.message);
    });
}

function renderPayments(paymentList) {
    const tbody = document.querySelector("#tablePayments tbody");
    const templateRow = document.querySelector("#template .trPayments");
    tbody.innerHTML = "";

    if (paymentList.length === 0) {
        const tr = document.querySelector("#template .trNoData").cloneNode(true);
        const colspan = templateRow.children.length;

        tr.querySelector(".tdText").setAttribute("colspan", colspan);
        tr.querySelector(".tdText").textContent = "데이터가 없습니다.";

        tbody.appendChild(tr);
    } else {
        paymentList.forEach(item => {
            const tr = templateRow.cloneNode(true);

            tr.querySelector(".tdId").textContent = item.id;
            tr.querySelector(".tdPaid").textContent = item.paid;
            switch (item.paid) {
                case "Y":
                    tr.querySelector(".tdPaid").classList.add("text-primary");
                    break;
                case "N":
                    tr.querySelector(".tdPaid").classList.add("text-danger");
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
            tr.querySelector(".tdPaidAt").textContent = item.paidAt ? formatDate(item.paidAt) : "-";

            tbody.appendChild(tr);
        });
    }
}

function setupEventListeners() {
    document.addEventListener("change", (e) => {
        if (e.target.matches("#selectYear, #selectTerm, #selectSchedule, #selectRoomType, #selectPaid, #selectGender")) {
            currentPage = 1;
            fetchAndRenderPayments();
        }
    });

    document.addEventListener("input", (e) => {
        if (e.target.matches("#inputStudentName, #inputPhone, #inputBirth")) {
            currentPage = 1;
            fetchAndRenderPayments();
        }
    });
}

window.addEventListener("DOMContentLoaded", () => {
    fetchAndRenderPayments();
    setupEventListeners();
});