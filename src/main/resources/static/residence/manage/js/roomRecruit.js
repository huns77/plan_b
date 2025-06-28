const urlParm = new URL(window.location.href).searchParams;
let currentPage = parseInt(urlParm.get("page") ?? "1");
let totalPages = 1;

function fetchAndRenderRoomRecruits() {
    const params = new URLSearchParams({
        page: currentPage
    }).toString();

    fetch(`/api/residence/manage/roomRecruits?${params}`, {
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
        renderRoomRecruits(json.result.items);
        renderPagination();
    }).catch(error => {
        alert(error.message);
    });
}

function getRoomTypes(gender) {
    return fetch(`/api/residence/manage/roomTypes?gender=${gender}`, {
        method: "get"
    }).then(res => res.json())
        .then(json => json.result);
}

function renderRoomRecruits(list) {
    const tbody = document.querySelector("#tableRoomRecruits tbody");
    const templateRoomRecruitsRow = document.querySelector("#template .trRoomRecruits");
    const templateNoDataRow = document.querySelector("#template .trNoData");
    tbody.innerHTML = "";

    if (list.length === 0) {
        const tr = templateNoDataRow.cloneNode(true);
        const colspan = templateRoomRecruitsRow.children.length;

        tr.querySelector(".tdText").setAttribute("colspan", colspan);
        tr.querySelector(".tdText").textContent = "데이터가 없습니다.";

        tbody.appendChild(tr);
    } else {
        list.forEach(item => {
            const tr = templateRoomRecruitsRow.cloneNode(true);

            // 입사신청이 접수된 방 모집정보 삭제 불가능하게 처리
            const checkbox = tr.querySelector(".inputCheckboxRoomRecruits");

            if (item.hasApplications === "Y") {
                checkbox.disabled = true;
            } else {
                checkbox.value = item.id;
            }

            tr.querySelector(".tdId").innerText = item.id;
            tr.querySelector(".tdSchedule").innerText = item.applicationScheduleName;
            tr.querySelector(".tdRoomType").innerText = item.roomTypeName;
            tr.querySelector(".tdGender").innerText = item.gender;
            tr.querySelector(".tdCapacity").innerText = item.capacity;
            tr.querySelector(".tdFee").innerText = item.fee.toLocaleString() + "원";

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
            fetchAndRenderRoomRecruits();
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
            fetchAndRenderRoomRecruits();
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
            fetchAndRenderRoomRecruits();
        });
    }
    paginationContainer.appendChild(nextLi);
}

function updateCheckAllCheckboxState() {
    const checkAll = document.getElementById("inputCheckboxCheckAll");
    const checkboxes = document.querySelectorAll("#tableRoomRecruits .inputCheckboxRoomRecruits:not(:disabled)");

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

function validateApplicationRoomForm() {
    const selectSchedules = document.getElementById("selectSchedules");
    const selectRoomType = document.getElementById("selectRoomType");
    const inputCapacity = document.getElementById("inputCapacity");
    const inputFee = document.getElementById("inputFee");

    if (selectSchedules.value === "") {
        alert("모집일정을 선택해주세요.");
        selectSchedules.focus();
        return false;
    }

    if (selectRoomType.value === "") {
        alert("방 종류를 선택해주세요.");
        selectRoomType.focus();
        return false;
    }

    const capacity = parseInt(inputCapacity.value);
    if (isNaN(capacity) || capacity <= 0) {
        alert("모집정원은 1 이상의 숫자여야 합니다.");
        inputCapacity.focus();
        return false;
    }

    const fee = parseInt(inputFee.value);
    if (isNaN(fee) || fee < 0) {
        alert("이용료는 0 이상의 숫자여야 합니다.");
        inputFee.focus();
        return false;
    }

    return true;
}

function saveApplicationRoom() {
    if (!validateApplicationRoomForm()) {
        return;
    }

    const selectSchedules = document.getElementById("selectSchedules");
    const selectRoomType = document.getElementById("selectRoomType");
    const selectGender = document.getElementById("selectGender");
    const inputCapacity = document.getElementById("inputCapacity");
    const inputFee = document.getElementById("inputFee");

    const param = {
        applicationScheduleId: selectSchedules.value,
        roomTypeId: selectRoomType.value,
        gender: selectGender.value,
        capacity: parseInt(inputCapacity.value),
        fee: parseInt(inputFee.value)
    };

    fetch("/api/residence/manage/roomRecruit", {
        method: "post",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(param)
    }).then((response) => {
        if (!response.ok) {
            return response.json().then(error => {
                throw new Error(error.message || "알 수 없는 서버 오류가 발생했습니다.");
            });
        }
        return response.json();
    })
        .then((json) => {
            inputCapacity.value = "";
            inputFee.value = "";

            alert("모집 정보가 등록되었습니다.");
            fetchAndRenderRoomRecruits();
        })
        .catch(error => {
            alert(error.message);
        });
}

async function deleteApplicationRoomList() {
    const checked = document.querySelectorAll("#tableRoomRecruits .inputCheckboxRoomRecruits:checked:not(:disabled)");
    const ids = [...checked].map(el => el.value);

    if (ids.length === 0) {
        alert("삭제할 모집 정보를 하나 이상 선택해주세요.");
        return;
    }

    if (!confirm("선택된 모집 정보를 정말로 삭제하시겠습니까?")) {
        return;
    }

    const deletePromises = ids.map(id =>
        fetch(`/api/residence/manage/roomRecruit/${id}`, {
            method: "delete"
        }).then(res => {
            if (!res.ok) {
                return res.json().then(error => {
                    throw new Error(error.message || `ID ${id} 모집 정보 삭제 중 알 수 없는 오류 발생`);
                });
            }
            return res.json();
        })
    );

    try {
        await Promise.all(deletePromises);
        alert("선택된 모집 정보가 삭제되었습니다.");
        fetchAndRenderRoomRecruits();
    } catch (error) {
        alert(error.message);
    }
}

window.addEventListener("DOMContentLoaded", () => {
    fetchAndRenderRoomRecruits();

    document.getElementById("selectGender").addEventListener("change", (e) => {
        getRoomTypes(e.target.value).then((roomTypes) => {
            const selectRoomType = document.getElementById("selectRoomType");
            selectRoomType.innerHTML = "";

            roomTypes.forEach((roomType) => {
                const optionRoomType = document.createElement("option");
                optionRoomType.value = roomType.id;
                optionRoomType.innerText = `${roomType.capacity}인실 (${roomType.gender})`;

                selectRoomType.appendChild(optionRoomType);
            });

        });
    });

    document.getElementById("buttonSaveRoomRecruits").addEventListener("click", () => {
        saveApplicationRoom();
    });

    document.getElementById("buttonDeleteRoomRecruits").addEventListener("click", () => {
        deleteApplicationRoomList();
    });

    document.getElementById("inputCheckboxCheckAll").addEventListener("change", (e) => {
        const checkboxes = document.querySelectorAll("#tableRoomRecruits .inputCheckboxRoomRecruits:not(:disabled)");
        checkboxes.forEach(cb => cb.checked = e.target.checked);
        updateCheckAllCheckboxState();
    });

    document.querySelector("#tableRoomRecruits tbody").addEventListener("change", (event) => {
        if (event.target.classList.contains("inputCheckboxRoomRecruits")) {
            updateCheckAllCheckboxState();
        }
    });
});