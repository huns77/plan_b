const urlParm = new URL(window.location.href).searchParams;
let currentPage = parseInt(urlParm.get("page") ?? "1");
let totalPages = 1;

function fetchAndRenderBuildingList() {
    const params = new URLSearchParams({
        page: currentPage
    }).toString();

    fetch(`/api/residence/manage/buildings?${params}`, {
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
        renderBuildingList(json.result.items);
        renderPagination(fetchAndRenderBuildingList);
    }).catch(error => {
        alert(error.message);
    });
}

function renderBuildingList(buildingList) {
    const tbodyBuildingList = document.getElementById("tbodyBuildingList");
    const templateRow = document.querySelector("#template .trBuilding");
    tbodyBuildingList.innerHTML = "";

    if (buildingList.length === 0) {
        const tr = document.querySelector("#template .trNoData").cloneNode(true);
        const colspan = templateRow.children.length;

        tr.querySelector(".tdText").setAttribute("colspan", colspan);
        tr.querySelector(".tdText").textContent = "데이터가 없습니다.";

        tbodyBuildingList.appendChild(tr);
    } else {
        buildingList.forEach(building => {
            const trBuilding = templateRow.cloneNode(true);

            if (building.images.length > 0) {
                trBuilding.querySelector(".imgBuildingImage").src = "/uploadFiles/" + building.images[0].imageLoc;
            }

            trBuilding.querySelector(".tdBuildingName").innerText = building.name;
            trBuilding.querySelector(".tdBuildingAddress").innerText = building.address;
            trBuilding.querySelector(".tdBuildingGroundFloors").innerText = building.groundFloors;
            trBuilding.querySelector(".tdBuildingBasementFloors").innerText = building.basementFloors;
            trBuilding.querySelector(".tdBuildingCreatedAt").innerText = building.createdAt ? formatDate(building.createdAt) : "-";

            tbodyBuildingList.appendChild(trBuilding);
        });
    }
}

window.addEventListener("DOMContentLoaded", () => {
    fetchAndRenderBuildingList();
});