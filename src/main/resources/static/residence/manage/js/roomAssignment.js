function fetchAndRender() {
    getRooms().then((roomList) => {
        renderRooms(roomList);
    });

    getApplications().then((list) => {
        renderApplications(list);
    });
}

function getRooms() {
    const scheduleId = document.getElementById("selectSchedule").value;
    const roomTypeId = document.getElementById("selectRoomType").value;

    const params = new URLSearchParams({
        applicationScheduleId: scheduleId,
        roomTypeId: roomTypeId
    }).toString();

    return fetch(`/api/residence/manage/availableRooms?${params}`)
        .then(response => {
            if (!response.ok) {
                return response.json().then(error => {
                    throw new Error(error.message || "알 수 없는 서버 오류가 발생했습니다.");
                });
            }
            return response.json();
        })
        .then(json => json.result)
        .catch(error => {
            alert(error.message);
        });
}

function renderRooms(roomList) {
    const divBuildingList = document.getElementById("divBuildingList");
    divBuildingList.innerHTML = "";

    if (roomList.length === 0) {
        const noRoomMessageDiv = document.getElementById("noAvailableRoomMessageTemplate").cloneNode(true);
        divBuildingList.appendChild(noRoomMessageDiv);
        return;
    }

    const roomsByBuilding = groupRoomsByBuilding(roomList);

    Object.entries(roomsByBuilding).forEach(([buildingName, rooms]) => {
        const buildingElement = createBuildingElement(buildingName, rooms);
        divBuildingList.appendChild(buildingElement);
    });
}

function groupRoomsByBuilding(roomList) {
    return roomList.reduce((grouped, room) => {
        const name = room.buildingName;
        if (!grouped[name]) {
            grouped[name] = [];
        }
        grouped[name].push(room);
        return grouped;
    }, {});
}

function createBuildingElement(buildingName, rooms) {
    const divBuilding = document.querySelector("#template .divBuilding").cloneNode(true);
    const divBuildingRoomList = divBuilding.querySelector(".divBuildingRoomList");

    divBuilding.querySelector(".spanBuildingName").innerText = buildingName;

    rooms.forEach(room => {
        const roomElement = createRoomElement(room);
        divBuildingRoomList.appendChild(roomElement);
    });

    return divBuilding;
}

function createRoomElement(room) {
    const divBuildingRoom = document.querySelector("#template .divBuildingRoom").cloneNode(true);
    divBuildingRoom.querySelector(".spanBuildingRoomInfo").innerText = `${room.number}호`;
    divBuildingRoom.dataset.roomId = room.id;

    const divSlotList = divBuildingRoom.querySelector(".divBuildingRoomSlotList");

    createSlots(divSlotList, room.capacity, room.assignments);

    return divBuildingRoom;
}

function createSlots(container, count, assignments = []) {
    for (let i = 0; i < count; i++) {
        const slot = document.querySelector("#template .divBuildingRoomSlot").cloneNode(true);
        const span = slot.querySelector(".spanBuildingRoomSlotInfo");

        const assigned = assignments[i];

        if (assigned) {
            span.innerText = assigned.studentName;
            span.dataset.assigned = "true";
            span.dataset.applicationId = assigned.id;
            slot.classList.remove("empty-slot");
            slot.classList.remove("temp-assigned");
        } else {
            span.innerText = "(비어있음)";
            slot.classList.add("empty-slot");

            slot.addEventListener("dragover", e => e.preventDefault());
            slot.addEventListener("drop", e => {
                e.preventDefault();
                const application = JSON.parse(e.dataTransfer.getData("application/json"));
                const applicationId = application.id.toString();

                document.querySelectorAll(".divBuildingRoomSlot .spanBuildingRoomSlotInfo").forEach(s => {
                    if (s.dataset.applicationId === applicationId) {
                        s.innerText = "(비어있음)";
                        delete s.dataset.applicationId;
                        s.closest(".divBuildingRoomSlot").classList.remove("temp-assigned");
                        s.closest(".divBuildingRoomSlot").classList.add("empty-slot");
                        s.closest(".divBuildingRoomSlot").style.cursor = "";
                    }
                });

                const currentSlotApplicationId = span.dataset.applicationId;
                if (currentSlotApplicationId && currentSlotApplicationId !== applicationId) {
                    const prevApplicantCard = document.querySelector(`.divApplication[data-application-id="${currentSlotApplicationId}"]`);
                    if (prevApplicantCard) {
                        prevApplicantCard.classList.remove("temp-assigned-applicant");
                    }
                }

                span.innerText = application.studentName;
                span.dataset.applicationId = applicationId;
                slot.classList.remove("empty-slot");
                slot.classList.add("temp-assigned");
                slot.style.cursor = "pointer";

                const applicantCard = document.querySelector(`.divApplication[data-application-id="${applicationId}"]`);
                if (applicantCard) {
                    applicantCard.classList.add("temp-assigned-applicant");
                }
            });

            slot.addEventListener("click", () => {
                if (slot.classList.contains("temp-assigned") && !span.dataset.assigned) {
                    const applicationId = span.dataset.applicationId;
                    if (applicationId) {
                        const applicantCard = document.querySelector(`.divApplication[data-application-id="${applicationId}"]`);
                        if (applicantCard) {
                            applicantCard.classList.remove("temp-assigned-applicant");
                        }
                    }
                    span.innerText = "(비어있음)";
                    delete span.dataset.applicationId;
                    slot.classList.remove("temp-assigned");
                    slot.classList.add("empty-slot");
                    slot.style.cursor = "";
                }
            });
        }

        container.appendChild(slot);
    }
}

function getApplications() {
    const scheduleId = document.getElementById("selectSchedule").value;
    const roomTypeId = document.getElementById("selectRoomType").value;

    const params = new URLSearchParams({
        applicationScheduleId: scheduleId,
        roomTypeId: roomTypeId
    }).toString();

    return fetch(`/api/residence/manage/roomRecruitApplications?${params}`)
        .then(response => {
            if (!response.ok) {
                return response.json().then(error => {
                    throw new Error(error.message || "알 수 없는 서버 오류가 발생했습니다.");
                });
            }
            return response.json();
        })
        .then(json => json.result)
        .catch(error => {
            alert(error.message);
        });
}

function renderApplications(list) {
    const divApplicationList = document.getElementById("divApplicationList");
    divApplicationList.innerHTML = "";

    if (list.length === 0) {
        const noApplicantMessageDiv = document.getElementById("noApplicantMessageTemplate").cloneNode(true);
        divApplicationList.appendChild(noApplicantMessageDiv);
        return;
    }

    list.forEach(application => {
        const divApplication = document.querySelector("#template .divApplication").cloneNode(true);
        const genderClass = application.gender === "M" ? "bi-person-standing" : "bi-person-standing-dress";

        divApplication.dataset.applicationId = application.id;
        divApplication.draggable = !application.isAssigned;

        if (application.isAssigned) {
            divApplication.classList.add("assigned");
        }

        divApplication.addEventListener("dragstart", (e) => {
            e.dataTransfer.setData("application/json", JSON.stringify(application));
        });

        divApplication.querySelector(".spanApplicationIcon").classList.add(genderClass);
        divApplication.querySelector(".spanName").innerText = application.studentName;
        divApplication.querySelector(".spanStudentNo").innerText = application.studentNo;

        const spanIsAssigned = divApplication.querySelector(".spanIsAssigned");
        if (application.isAssigned) {
            spanIsAssigned.classList.add("text-success");
            spanIsAssigned.classList.remove("text-secondary");
        } else {
            spanIsAssigned.classList.add("text-secondary");
            spanIsAssigned.classList.remove("text-success");
        }

        divApplicationList.appendChild(divApplication);
    });
}

function assignRoom() {
    const roomAssignments = [];

    document.querySelectorAll(".divBuildingRoom").forEach(roomEl => {
        const roomId = roomEl.dataset.roomId;
        const assignedApplications = [];

        roomEl.querySelectorAll(".spanBuildingRoomSlotInfo").forEach(span => {
            if ((!span.dataset.assigned || span.dataset.assigned === "false") && span.dataset.applicationId) {
                assignedApplications.push(span.dataset.applicationId);
            }
        });
        
        if (assignedApplications.length > 0) {
            roomAssignments.push({
                roomId: parseInt(roomId),
                applicationIds: assignedApplications.map(id => parseInt(id))
            });
        }
    });

    if (roomAssignments.length === 0) {
        alert("배정할 방이 없습니다. 지원자를 방 슬롯에 드래그하여 배정해주세요.");
        return;
    }

    if (!confirm("정말로 방을 배정하시겠습니까?")) {
        return;
    }

    fetch(`/api/residence/manage/roomAssignment`, {
        method: "post",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(roomAssignments)
    }).then(response => {
        if (!response.ok) {
            return response.json().then(error => {
                throw new Error(error.message || "방 배정 중 오류가 발생했습니다.");
            });
        }
        return response.json();
    }).then(() => {
        alert("방 배정이 완료되었습니다.");
        fetchAndRender();
    }).catch(error => {
        alert(error.message);
    });
}

window.addEventListener("DOMContentLoaded", () => {
    document.addEventListener("change", (event) => {
        if (event.target.matches("#selectSchedule, #selectRoomType")) {
            fetchAndRender();
        }
    });

    document.getElementById("selectSchedule")
        .dispatchEvent(new Event("change", {bubbles: true}));

    document.getElementById("buttonAssignRoom").addEventListener("click", () => {
        assignRoom();
    });

    document.getElementById("buttonCancel").addEventListener("click", () => {
        document.querySelectorAll(".divBuildingRoomSlot .spanBuildingRoomSlotInfo").forEach(span => {
            if (!span.dataset.assigned || span.dataset.assigned === "false") {
                const applicationId = span.dataset.applicationId;
                if (applicationId) {
                    const applicantCard = document.querySelector(`.divApplication[data-application-id="${applicationId}"]`);
                    if (applicantCard) {
                        applicantCard.classList.remove("temp-assigned-applicant");
                    }
                }
                span.innerText = "(비어있음)";
                delete span.dataset.applicationId;
                span.closest(".divBuildingRoomSlot").classList.remove("temp-assigned");
                span.closest(".divBuildingRoomSlot").classList.add("empty-slot");
            }
        });
    });
});