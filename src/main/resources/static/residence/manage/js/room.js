function getRoomList(buildingId) {
    return fetch(`/api/residence/manage/rooms?buildingId=${buildingId}`, {
        method: "get"
    }).then(response => {
        if (!response.ok) {
            return response.json().then(error => {
                throw new Error(error.message || "알 수 없는 서버 오류가 발생했습니다.");
            });
        }
        return response.json();
    }).then(json => json.result)
        .catch(error => {
            alert(error.message);
        });
}

function validateSetRoomType() {
    const selectBuilding = document.getElementById("selectBuilding");
    const selectRoomType = document.getElementById("selectRoomType");
    const inputCheckboxRoomList = document.querySelectorAll(".inputCheckboxRoom:checked");

    if (!selectBuilding.value) {
        alert("기숙사를 선택해주세요.");
        selectBuilding.focus();
        return false;
    }

    if (!selectRoomType.value) {
        alert("방 종류를 선택해주세요.");
        selectRoomType.focus();
        return false;
    }

    if (inputCheckboxRoomList.length === 0) {
        alert("설정할 방을 하나 이상 선택해주세요.");
        return false;
    }

    return true;
}

function setRoomType() {
    if (!validateSetRoomType()) {
        return;
    }

    if (!confirm("정말로 등록하시겠습니까?")) {
        return;
    }

    const selectRoomType = document.getElementById("selectRoomType");
    const inputCheckboxRoomList = document.querySelectorAll(".inputCheckboxRoom:checked");

    const param = {
        roomTypeId: parseInt(selectRoomType.value),
        roomIdList: [...inputCheckboxRoomList].map(room => parseInt(room.value))
    };

    fetch("/api/residence/manage/rooms", {
        method: "put",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(param)
    }).then(response => {
        if (!response.ok) {
            return response.json().then(error => {
                throw new Error(error.message || "알 수 없는 서버 오류가 발생했습니다.");
            });
        }
        return response.json();
    }).then((json) => {
        const buildingId = document.getElementById("selectBuilding").value;
        getRoomList(buildingId).then(roomList => {
            renderRoomList(roomList);
        });
        alert("방 종류가 설정되었습니다.");
    }).catch(error => {
        alert(error.message);
    });
}

function renderRoomList(roomList) {
    const divRoomList = document.getElementById("divRoomList");
    divRoomList.innerHTML = "";

    if (Object.keys(roomList).length === 0) {
        const noRoomMessageDiv = document.getElementById("noRoomMessageTemplate").cloneNode(true);
        divRoomList.appendChild(noRoomMessageDiv);
        return;
    }

    Object.entries(roomList)
        .forEach(([floor, rooms]) => {
            const divFloorList = document.querySelector("#template .divFloorList").cloneNode(true);
            const divFloor = divFloorList.querySelector(".divFloor");
            divFloor.innerText = `${floor}층`;

            const divFloorRoomList = divFloorList.querySelector(".divFloorRoomList");

            rooms.sort((a, b) => a.number - b.number).forEach((room) => {
                const labelFloorRoom = document.querySelector("#template .labelFloorRoom").cloneNode(true);
                const inputCheckboxRoom = labelFloorRoom.querySelector(".inputCheckboxRoom");
                inputCheckboxRoom.value = room.id;

                const spanRoomNumber = labelFloorRoom.querySelector(".spanRoomNumber");
                spanRoomNumber.innerText = `${room.number}`;

                const roomDetails = labelFloorRoom.querySelector(".room-details");
                roomDetails.innerText = `${room.capacity !== 0 ? `${room.capacity}인실` : `설정안됨`}`; // 인실 정보 표시

                const roomIconContainer = labelFloorRoom.querySelector(".room-icon-container"); // 아이콘 컨테이너

                if (room.gender) {
                    roomIconContainer.innerHTML = "";

                    inputCheckboxRoom.disabled = true;
                    labelFloorRoom.classList.add("disabled-room");

                    for (let i = 0; i < room.capacity; i++) {
                        const icon = document.createElement("i");
                        icon.style.fontSize = "2rem"; // 아이콘 크기 고정
                        if (room.gender === "M") {
                            icon.classList.add("bi", "bi-person-standing");
                            labelFloorRoom.classList.add("male-room");
                        } else if (room.gender === "F") {
                            icon.classList.add("bi", "bi-person-standing-dress");
                            labelFloorRoom.classList.add("female-room");
                        }
                        roomIconContainer.appendChild(icon);
                    }
                }

                // 체크박스 상태에 따라 'selected' 클래스 추가/제거 (초기 렌더링 시)
                if (inputCheckboxRoom.checked) {
                    labelFloorRoom.classList.add("selected");
                } else {
                    labelFloorRoom.classList.remove("selected");
                }

                divFloorRoomList.appendChild(labelFloorRoom);
            });

            divRoomList.appendChild(divFloorList);
        });
}


window.addEventListener("DOMContentLoaded", () => {
    const selectBuilding = document.getElementById("selectBuilding");
    const selectRoomType = document.getElementById("selectRoomType"); // selectRoomType 요소 가져오기

    selectBuilding.addEventListener("change", (event) => {
        getRoomList(event.target.value).then(roomList => {
            renderRoomList(roomList);
        });
    });

    // 초기 진입시
    selectBuilding.dispatchEvent(new Event("change"));

    const buttonSetRoomType = document.getElementById("buttonSetRoomType");

    buttonSetRoomType.addEventListener("click", () => {
        setRoomType();
    });

    // 전체 선택 해제 버튼
    const buttonUncheckRoom = document.getElementById("buttonUncheckRoom");

    // 전체 선택 해제
    buttonUncheckRoom.addEventListener("click", () => {
        document.querySelectorAll("#divRoomList .inputCheckboxRoom").forEach(input => {
            input.checked = false;
            // change 이벤트를 수동으로 발생시켜 스타일을 업데이트
            input.dispatchEvent(new Event("change", {bubbles: true}));
        });
    });

    const divRoomList = document.getElementById("divRoomList");

    // 이벤트 위임: divRoomList에 한 번만 리스너 등록
    divRoomList.addEventListener("change", (event) => {
        if (event.target.classList.contains("inputCheckboxRoom")) {
            const label = event.target.closest("label.room-card");
            if (!label) return;

            // disabled 상태의 방은 클릭해도 선택되지 않도록 조건 추가
            if (event.target.disabled) {
                event.target.checked = false; // 혹시라도 체크되면 강제로 해제
                return;
            }

            // 현재 선택된 방 종류(roomType)의 성별
            const selectedRoomTypeOption = selectRoomType.options[selectRoomType.selectedIndex];
            const roomTypeText = selectedRoomTypeOption.textContent;
            const selectedGender = roomTypeText.includes("M") ? "M" : (roomTypeText.includes("F") ? "F" : null);

            // 선택 해제 시, 이전에 추가된 성별 클래스 제거
            label.classList.remove("male-room", "female-room");

            if (event.target.checked) {
                label.classList.add("selected");
                // 선택된 성별에 따라 클래스 추가
                if (selectedGender === "M") {
                    label.classList.add("male-room");
                } else if (selectedGender === "F") {
                    label.classList.add("female-room");
                }
            } else {
                label.classList.remove("selected");
            }
        }
    });

    selectRoomType.addEventListener("change", (event) => {
        const selectedRoomTypeOption = event.target.options[event.target.selectedIndex];
        const roomTypeText = selectedRoomTypeOption.textContent;
        const newSelectedGender = roomTypeText.includes("M") ? "M" : (roomTypeText.includes("F") ? "F" : null);

        // 현재 체크된 모든 방 찾기
        const inputCheckboxRoomList = document.querySelectorAll(".inputCheckboxRoom:checked");

        inputCheckboxRoomList.forEach(input => {
            const label = input.closest("label.room-card");
            if (!label) return;

            // 기존 성별 클래스 제거
            label.classList.remove("male-room", "female-room");

            // 새로운 성별에 따라 클래스 추가 (선택된 상태인 경우에만)
            if (input.checked) { // 선택된 방만 색상 변경
                if (newSelectedGender === "M") {
                    label.classList.add("male-room");
                } else if (newSelectedGender === "F") {
                    label.classList.add("female-room");
                }
            }
        });
    });
});