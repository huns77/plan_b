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
                throw new Error(error);
            });
        }
        return response.json();
    }).then(json => {
        totalPages = Math.max(1, json.result.totalPages);
        renderBuildingList(json.result.items);
        renderPagination();
    }).catch(error => {
        console.log(error);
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
            fetchAndRenderBuildingList();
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
            fetchAndRenderBuildingList();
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
            fetchAndRenderBuildingList();
        });
    }
    paginationContainer.appendChild(nextLi);
}

window.addEventListener("DOMContentLoaded", () => {
    fetchAndRenderBuildingList();
});