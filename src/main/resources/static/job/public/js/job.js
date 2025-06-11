// 판매자 페이지 메뉴 관련 함수들
function openCertainMenuBtn(dom) {
    const sellerSomethingManagementDetailDiv = dom;
    const collapseInstance = bootstrap.Collapse.getOrCreateInstance(sellerSomethingManagementDetailDiv);
    if (sellerSomethingManagementDetailDiv.classList.contains("show")) {
        collapseInstance.hide();
    } else {
        collapseInstance.show();
        document.querySelectorAll(".jobStudentMenuBtnWrapper a");
    }
}

function openJobCareerMenu() {
    openCertainMenuBtn(document.querySelector(".jobCareerDetailMenuDiv"));
}

function openJobProgramMenu() {
    openCertainMenuBtn(document.querySelector(".jobProgramDetailMenuDiv"));
}

function openJobConsultMenu() {
    openCertainMenuBtn(document.querySelector(".jobConsultDetailMenuDiv"));
}

function openJobIdeaMenu() {
    openCertainMenuBtn(document.querySelector(".jobIdeaDetailMenuDiv"));
}

function openJobReserveMenu() {
    openCertainMenuBtn(document.querySelector(".jobReserveDetailMenuDiv"));
}


// 메뉴 - 다른 버튼들 클릭 색상 없애기
// function removeMenuClickColor() {
//     document.querySelectorAll(".sellerMenuBtnWrapper span").forEach(span => {
//         span.classList.remove("selected-menu-font-color");
//     });
// }