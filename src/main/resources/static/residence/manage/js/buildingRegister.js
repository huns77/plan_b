let floorRoomCounts = [];

function restrictNumericInput(target) {
    target.value = target.value.replace(/[^0-9]/g, "");

    if (target.value.length > target.maxLength) {
        target.value = target.value.slice(0, target.maxLength);
    }

    const maxValue = parseInt(target.max);
    const currentValue = parseInt(target.value);

    if (!isNaN(maxValue) && !isNaN(currentValue) && currentValue > maxValue) {
        target.value = maxValue;
    }
}

function validateBuildingForm() {
    const inputName = document.getElementById("inputName");
    const inputAddress = document.getElementById("inputAddress");
    const inputGroundFloors = document.getElementById("inputGroundFloors");
    const inputBasementFloors = document.getElementById("inputBasementFloors");
    const inputFiles = document.getElementById("inputFiles");

    if (inputName.value.trim() === "") {
        alert("기숙사명을 입력하세요.");
        inputName.focus();
        return false;
    }

    if (inputAddress.value.trim() === "") {
        alert("주소를 입력하세요.");
        inputAddress.focus();
        return false;
    }

    const groundFloors = parseInt(inputGroundFloors.value);
    if (isNaN(groundFloors) || groundFloors < 0 || groundFloors > 10) {
        alert("지상층은 0에서 10 사이의 숫자여야 합니다.");
        inputGroundFloors.focus();
        return false;
    }

    const basementFloors = parseInt(inputBasementFloors.value);
    if (isNaN(basementFloors) || basementFloors < 0 || basementFloors > 10) {
        alert("지하층은 0에서 10 사이의 숫자여야 합니다.");
        inputBasementFloors.focus();
        return false;
    }

    for (let i = 0; i < floorRoomCounts.length; i++) {
        const roomCount = floorRoomCounts[i];
        if (isNaN(roomCount) || roomCount < 0 || roomCount > 10) {
            alert(`${i + 1}층 객실 수는 0에서 10 사이의 숫자여야 합니다.`);
            document.querySelectorAll(".inputFloorRoomCount")[i].focus();
            return false;
        }
    }

    if (inputFiles.files.length === 0) {
        alert("기숙사 사진을 선택해주세요.");
        inputFiles.focus();
        return false;
    }

    return true;
}

function renderFloorRoomList(floorCount) {
    const divFloorRoomList = document.getElementById("divFloorRoomList");
    divFloorRoomList.innerHTML = "";
    floorRoomCounts = Array.from({length: floorCount}, () => 0);

    if (floorCount === 0) {
        const emptyMessageDiv = document.createElement("div");
        emptyMessageDiv.classList.add("text-center", "text-muted", "mt-5");
        emptyMessageDiv.innerText = "지상층이 설정되지 않아 층별 객실 수를 표시할 수 없습니다.";
        divFloorRoomList.appendChild(emptyMessageDiv);
    } else {
        for (let i = 0; i < floorCount; i++) {
            const divFloorRoom = document.querySelector("#template .divFloorRoom").cloneNode(true);
            const spanFloorNumber = divFloorRoom.querySelector(".spanFloorNumber");
            const inputFloorRoomCount = divFloorRoom.querySelector(".inputFloorRoomCount");

            spanFloorNumber.innerText = `${i + 1}층 객실 수`;

            inputFloorRoomCount.addEventListener("input", () => {
                const roomCount = parseInt(inputFloorRoomCount.value);
                if (!isNaN(roomCount)) {
                    floorRoomCounts[i] = roomCount;
                } else {
                    floorRoomCounts[i] = 0;
                }
            });

            divFloorRoomList.appendChild(divFloorRoom);
        }
    }
}

function registerBuilding() {
    if (!validateBuildingForm()) {
        return;
    }

    if (!confirm("정말로 등록하시겠습니까?")) {
        return;
    }

    const inputName = document.getElementById("inputName");
    const inputAddress = document.getElementById("inputAddress");
    const inputGroundFloors = document.getElementById("inputGroundFloors");
    const inputBasementFloors = document.getElementById("inputBasementFloors");
    const inputFiles = document.getElementById("inputFiles");

    const param = {
        name: inputName.value,
        address: inputAddress.value,
        groundFloors: parseInt(inputGroundFloors.value),
        basementFloors: parseInt(inputBasementFloors.value),
        floorRoomCounts: floorRoomCounts
    };

    const formData = new FormData();

    formData.append("request", new Blob([JSON.stringify(param)], {type: "application/json"}));

    for (const file of inputFiles.files) {
        formData.append("uploadFiles", file);
    }

    fetch("/api/residence/manage/building", {
        method: "post",
        body: formData
    })
        .then(response => {
            if (!response.ok) {
                return response.json().then(error => {
                    throw new Error(error.message || "알 수 없는 서버 오류가 발생했습니다.");
                });
            }
            return response.json();
        })
        .then((json) => {
            inputName.value = "";
            inputAddress.value = "";
            inputGroundFloors.value = "";
            inputBasementFloors.value = "";
            inputFiles.value = "";
            floorRoomCounts.length = 0;
            renderFloorRoomList(0);

            alert("등록 되었습니다.");
        })
        .catch(error => {
            alert(error.message);
        });
}

window.addEventListener("DOMContentLoaded", () => {
    const inputAddress = document.getElementById("inputAddress");
    const inputGroundFloors = document.getElementById("inputGroundFloors");
    const btnAssignBuilding = document.getElementById("btnAssignBuilding");
    const btnResetAddress = document.getElementById("btnResetAddress");

    inputAddress.addEventListener("click", () => {
        new daum.Postcode({
            oncomplete: (data) => {
                inputAddress.value = data.roadAddress;
            }
        }).open();
    });

    btnResetAddress.addEventListener("click", () => {
        inputAddress.value = "";
        inputAddress.focus();
    });

    inputGroundFloors.addEventListener("change", () => {
        const floorCount = parseInt(inputGroundFloors.value);
        renderFloorRoomList(isNaN(floorCount) ? 0 : floorCount);
    });

    btnAssignBuilding.addEventListener("click", () => {
        registerBuilding();
    });

    renderFloorRoomList(0);
});