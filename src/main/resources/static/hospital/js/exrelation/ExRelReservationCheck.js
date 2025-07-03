// 전역 상태 변수
let isAllTimeSelected = false;
let selectedDate = '';
let selectedTimes = [];
let closeTargets = []; // 예약 닫기 대상

// 페이지 로드 후 실행
window.addEventListener("DOMContentLoaded", () => {
    const today = new Date().toISOString().split('T')[0];  // "YYYY-MM-DD"

    // 1) 오늘 이전 날짜 선택 못하도록 제한
    const openInput   = document.getElementById("openReservationDate");
    // const searchInput = document.getElementById("searchReservationDate");
    if (openInput)   openInput.min   = today;
    // if (searchInput) searchInput.min = today;

    // 2) 기본값으로 오늘 날짜 세팅
    document.getElementById("searchReservationDate").value = today;
    if (openInput)   openInput.value   = today;
    // if (searchInput) searchInput.value = today;

    // 3) 오늘 날짜 기준으로 초기 UI 그리기
    // — 예약 시간 개방 섹션
    showTimeSection();
    generateTimeButtons();

    // — 예약자 목록 조회
    loadReservationList();

    // 4) 기존 이벤트 바인딩
    openInput?.addEventListener("change", () => {
        showTimeSection();
        generateTimeButtons();
    });
    document.getElementById("confirmReservationBtn")
        ?.addEventListener("click", submitReservationToServer);
});

// 오늘 이전 날짜 선택 못하도록 제한
const setTodayAsMinDate = () => {
    const input = document.getElementById("openReservationDate");
    const today = new Date();
    if (input) {
        input.min = today.toISOString().split('T')[0]; //YYYY-mm-dd 형식
    }
};

// 시간 버튼 영역 보이게 하기
const showTimeSection = () => {
    document.getElementById("timeSelectionSection")?.classList.remove("d-none");
};

// 시간 버튼 생성 (오전/오후, 점심시간 제외)
const generateTimeButtons = async () => {
    isAllTimeSelected = false;

    // 🔹 선택 상태 초기화 (이 부분 추가)
    selectedTimes = [];
    closeTargets = [];
    document.getElementById("cancelReservationOpenBtn")?.classList.add("d-none");
    document.getElementById("submitOpenReservationBtn")?.classList.add("d-none");

    const amContainer = document.getElementById("reservationTimeButtonsAm");
    const pmContainer = document.getElementById("reservationTimeButtonsPm");
    if (!amContainer || !pmContainer) return; // 요소가 없으면 함수 종료

    amContainer.innerHTML = '';
    pmContainer.innerHTML = '';

    const date = document.getElementById("openReservationDate")?.value;
    if (!date) return;

    // 🔹 서버에서 해당 날짜의 예약된 시간 가져오기
    let openedTimes = [];
    try {
        const res = await fetch(`/api/hosp/exrelation/showAlreadyRegisteredReservationDateTime?date=${date}`);
        if (res.ok) {
            openedTimes = await res.json(); // ["09:00", "10:30", ...]
        }
    } catch (e) {
        console.error("예약 시간 불러오기 실패:", e);
    }

    for (let hour = 9; hour <= 17; hour++) {
        if (hour === 13) continue;

        ["00", "30"].forEach(min => {
            const time = `${String(hour).padStart(2, '0')}:${min}`;
            const btn = document.createElement("button");
            btn.textContent = time;
            btn.setAttribute('type', 'button'); // type 속성 추가

            // 개방된 시간인 경우
            if (openedTimes.includes(time)) {
                btn.className = "btn btn-secondary text-white opacity-75 rounded-0 opened-time"; // opened-time 클래스 추가
                btn.innerHTML = `<s>${time}</s>`;
                btn.onclick = () => {
                    // 선택 중 서로 다른 종류인지 체크
                    if (selectedTimes.length > 0) {
                        alert("예약 개방 시간과 취소 시간은 동시에 선택할 수 없습니다.\n한 번에 한 종류의 작업만 해주세요.");
                        return;
                    }

                    btn.classList.toggle("btn-danger");

                    const timeValue = btn.textContent.trim(); // 텍스트만 추출
                    const idx = closeTargets.indexOf(timeValue);
                    if (idx > -1) {
                        closeTargets.splice(idx, 1);
                    } else {
                        closeTargets.push(timeValue);
                    }

                    // 취소 버튼 표시
                    const cancelBtn = document.getElementById("cancelReservationOpenBtn");
                    cancelBtn?.classList.toggle("d-none", closeTargets.length === 0);
                };
            }
            // 개방되지 않은 시간인 경우
            else {
                btn.className = "btn btn-outline-secondary rounded-0";
                btn.onclick = () => {
                    // 취소 대상이 이미 선택된 경우: 동시에 선택 방지
                    if (closeTargets.length > 0) {
                        alert("예약 개방 시간과 취소 시간은 동시에 선택할 수 없습니다.\n한 번에 한 종류의 작업만 해주세요.");
                        return;
                    }

                    const isSelected = btn.classList.toggle("btn-primary");
                    btn.classList.toggle("active", isSelected);
                    if (isSelected) {
                        btn.classList.remove("btn-outline-secondary");
                        selectedTimes.push(time);
                    } else {
                        btn.classList.add("btn-outline-secondary");
                        btn.classList.add("rounded-0");
                        selectedTimes = selectedTimes.filter(t => t !== time);
                    }

                    const openBtn = document.querySelector("#submitOpenReservationBtn");
                    if (openBtn) openBtn.classList.toggle("d-none", selectedTimes.length === 0);
                };
            }

            (hour < 12 ? amContainer : pmContainer).appendChild(btn);
        });
    }
};

// 예약 개방 버튼 클릭 시 모달 보여주기
const submitOpenReservation = () => {
    const date = document.getElementById("openReservationDate")?.value;
    // active 클래스를 가진 버튼을 모두 찾습니다.
    const selectedButtons = document.querySelectorAll("#reservationTimeButtonsAm .active, #reservationTimeButtonsPm .active");

    if (!date || selectedButtons.length === 0) {
        alert("날짜와 시간을 선택해주세요.");
        return;
    }

    selectedDate = date;
    // selectedTimes를 다시 구성합니다.
    selectedTimes = Array.from(selectedButtons).map(btn => btn.textContent.trim());

    const container = document.getElementById("reservationConfirmContent");
    if (!container) return;

    const amTimes = selectedTimes.filter(t => parseInt(t.split(":")[0], 10) < 12);
    const pmTimes = selectedTimes.filter(t => parseInt(t.split(":")[0], 10) >= 12);

    // 유틸: 시간 배열을 보기 좋게 정렬 & 줄바꿈
    const renderTimeList = times => {
        if (times.length === 0) return '<div class="text-muted">선택 없음</div>';
        const rows = [];
        for (let i = 0; i < times.length; i += 4) {
            rows.push(times.slice(i, i + 4).join(' &nbsp;&nbsp;&nbsp; '));
        }
        return rows.map(row => `<div class="mb-1">${row}</div>`).join('');
    };

    container.innerHTML = `
        <div class="mb-3">
            <div class="fw-bold mb-1">선택한 날짜</div>
            <div class="border rounded-0 p-2 bg-light">${selectedDate}</div>
        </div>

        <div class="mb-3">
            <div class="fw-bold mb-1">오전 시간</div>
            <div class="border rounded-0 p-2 bg-white" style="font-family: monospace;">
                ${renderTimeList(amTimes)}
            </div>
        </div>

        <div>
            <div class="fw-bold mb-1">오후 시간</div>
            <div class="border rounded-0 p-2 bg-white" style="font-family: monospace;">
                ${renderTimeList(pmTimes)}
            </div>
        </div>
    `;


    const modal = new bootstrap.Modal(document.getElementById("reservationConfirmModal"));
    modal.show();
};

// 모달에서 확인 버튼 클릭 → 서버로 전송
const doctorId = 3; // 실제 환경에서는 서버에서 주입하도록 설정하세요

const submitReservationToServer = () => {
    if (!selectedDate || selectedTimes.length === 0) return;

    const requests = selectedTimes.map(timeStr => {
        const [hh, mm] = timeStr.split(":");
        return {
            docId: doctorId,
            date: selectedDate,
            time: `${hh}:${mm}:00`
        };
    });

    fetch('/api/hosp/exrelation/registerReservationDateTime', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(requests)
    })
        .then(async res => {
            if (res.status === 409) {
                const conflictList = await res.json();
                const message = conflictList
                    .map(c => `- 날짜: ${c.date}, 시간: ${c.time.substring(0,5)}`)
                    .join('\n');
                alert(`이미 등록된 예약이 있습니다:\n${message}`);
            } else if (res.ok) {
                alert("예약 개방이 완료되었습니다.");
                bootstrap.Modal.getInstance(document.getElementById("reservationConfirmModal")).hide();
                generateTimeButtons(); // UI 다시 갱신
                // location.reload();
            } else {
                alert("오류가 발생했습니다. 관리자에게 문의하세요.");
            }
        })
        .catch(e => {
            console.error(e);
            alert("서버 요청 중 오류가 발생했습니다.");
        });
};

// 예약자 목록 조회 예시
const loadReservationList = async () => {
    const date = document.getElementById("searchReservationDate")?.value;
    if (!date) return;

    try {
        const res = await fetch(`/api/hosp/exrelation/reservationList?date=${date}`);
        if (!res.ok) throw new Error("조회 실패");

        const data = await res.json();
        const list = document.getElementById("reservationList");
        if (!list) return;

        list.innerHTML = '';

        if (data.length === 0) {
            list.innerHTML = `<div class="text-muted text-center py-3">예약자가 없습니다.</div>`;
            return;
        }

        data.forEach(resv => {
            const birth = new Date(resv.birth);
            const age = new Date().getFullYear() - birth.getFullYear();

            const time = resv.hospResTimeDetailDto.time?.substring(0, 5);
            const doc = resv.hospResTimeDetailDto.hospDocDto;

            const item = document.createElement("div");
            item.className = "list-group-item rounded-0";

            if (resv.enter) {
                item.innerHTML = `
                <div class="fw-semibold mb-1">${resv.name} (${resv.studentNo})</div>
                <div class="row mb-2 small text-secondary">
                    <div class="col">나이: ${age}세 (${resv.birth})</div>
                    <div class="col">성별: ${resv.gender === 'M' ? '남자' : '여자'}</div>
                    <div class="col">전화번호: ${resv.phone}</div>
                </div>
                <div class="row mb-2 small">
                    <div class="col">📅 예약일시: ${resv.hospResTimeDetailDto.date} - ${time}</div>
                    <div class="col">🩺 담당의사: ${doc.name} (${doc.specialty})</div>
                    <div class="col">📝 증상: ${resv.comment}</div>
                </div>
                <div class="row small text-secondary">
                    <div class="col">예약 등록일: ${resv.createdAt.substring(0, 10)} - ${resv.createdAt.substring(11, 16)}</div>
                </div>
            `;

            } else {
                item.innerHTML = `
                <div class="fw-semibold mb-1">${resv.name} (${resv.studentNo})</div>
                <div class="row mb-2 small text-secondary">
                    <div class="col">나이: ${age}세 (${resv.birth})</div>
                    <div class="col">성별: ${resv.gender === 'M' ? '남자' : '여자'}</div>
                    <div class="col">전화번호: ${resv.phone}</div>
                </div>
                <div class="row mb-2 small">
                    <div class="col">📅 예약일시: ${resv.hospResTimeDetailDto.date} - ${time}</div>
                    <div class="col">🩺 담당의사: ${doc.name} (${doc.specialty})</div>
                    <div class="col">📝 증상: ${resv.comment}</div>
                </div>
                <div class="row small text-secondary">
                    <div class="col">예약 등록일: ${resv.createdAt.substring(0, 10)} - ${resv.createdAt.substring(11, 16)}</div>
                    <div class="col text-end">
                        <button class="btn btn-sm btn-outline-danger rounded-0" onclick="cancelReservation(${resv.id})">
                            예약 취소
                        </button>
                    </div>
                </div>
            `;
            }

            list.appendChild(item);
        });

    } catch (e) {
        console.error(e);
        alert("예약자 목록 조회 중 오류가 발생했습니다.");
    }
};

const cancelReservation = async (resvId) => {
    if (!confirm("해당 예약을 취소하시겠습니까?")) return;

    try {
        const res = await fetch(`/api/hosp/exrelation/cancelReservation/${resvId}`, {
            method: 'DELETE'
        });

        if (res.ok) {
            alert("예약이 취소되었습니다.");
            loadReservationList(); // 목록 새로고침
            // location.reload();
        } else {
            alert("예약 취소에 실패했습니다. 관리자에게 문의하세요.");
        }
    } catch (e) {
        console.error(e);
        alert("서버 오류로 예약 취소에 실패했습니다.");
    }
};

const confirmCancelReservationOpen = async () => {
    const date = document.getElementById("openReservationDate")?.value;
    let conflicts = [];

    for (const time of closeTargets) {
        const res = await fetch(`/api/hosp/exrelation/reservationList?date=${date}`);
        if (res.ok) {
            const data = await res.json();
            const hasRes = data.filter(d => d.hospResTimeDetailDto?.time?.startsWith(time));
            if (hasRes.length > 0) {
                conflicts.push({ time, users: hasRes });
            }
        }
    }

    if (conflicts.length > 0) {
        let message = "해당 시간에 예약자가 있어 예약 닫기를 할 수 없습니다.\n\n";

        for (const c of conflicts) {
            message += `⏰ ${c.time} → `;
            message += c.users.map(u => `${u.name}(${u.studentNo})`).join(", ") + "\n";
        }

        alert(message);
        // 📌 예약자 있는 시간 처리 후 alert만 띄우고, 해당 날짜의 예약자 목록 보여주기
        const searchDateInput = document.getElementById("searchReservationDate");
        if (searchDateInput) {
            searchDateInput.value = date;
            loadReservationList();
        }

        // 선택 상태는 그대로 유지하고, 모달은 띄우지 않음
        return;
    }

    // 예약자 없을 시 → 모달로 시간 보여주기
    // (충돌이 없을 때) 모달에 날짜·시간 리스트 업데이트
    document.getElementById("cancelReservationDate").textContent = date;

    // 오전/오후로 분리
    const amTimes = closeTargets.filter(t => parseInt(t.split(":")[0],10) < 12);
    const pmTimes = closeTargets.filter(t => parseInt(t.split(":")[0],10) >= 12);

    // 리스트 렌더러
    const renderList = times => {
        if (times.length === 0) return '<div class="text-muted">선택 없음</div>';
        const rows = [];
        for (let i = 0; i < times.length; i += 4) {
            rows.push(times.slice(i, i+4).join(' &nbsp;&nbsp;&nbsp; '));
        }
        return rows.map(r => `<div class="mb-1">${r}</div>`).join('');
    };

    document.getElementById("cancelReservationAmList").innerHTML = renderList(amTimes);
    document.getElementById("cancelReservationPmList").innerHTML = renderList(pmTimes);

    // 모달 띄우기
    new bootstrap.Modal(document.getElementById("cancelReservationModal")).show();
};


const submitCancelReservation = async () => {
    const date = document.getElementById("openReservationDate")?.value;
    const payload = closeTargets.map(time => ({ date, time }));

    const res = await fetch(`/api/hosp/exrelation/cancelReservationTime`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
    });

    if (res.ok) {
        alert("예약 개방 취소가 완료되었습니다.");
        closeTargets = [];
        document.getElementById("cancelReservationOpenBtn")?.classList.add("d-none");
        bootstrap.Modal.getInstance(document.getElementById("cancelReservationModal"))?.hide();
        generateTimeButtons();
        // location.reload();

    } else {
        alert("예약 개방 취소 중 오류가 발생했습니다.");
    }
};


/**
 * 🔵 전체 시간 개방 토글
 * 개방되지 않은 시간 버튼만 대상으로 선택/해제를 토글합니다.
 */
function selectAllOpenableTimes() {
    // 1) '전체 개방 취소' 모드 초기화
    closeTargets = [];
    document.getElementById("cancelReservationOpenBtn")?.classList.add("d-none");
    document.querySelectorAll(".btn-danger")?.forEach(b => b.classList.remove("btn-danger"));

    // 2) 토글 대상이 되는 모든 버튼을 찾습니다.
    //    'opened-time' 클래스가 없는 모든 버튼을 선택합니다.
    const targetBtns = document.querySelectorAll("#reservationTimeButtonsAm button:not(.opened-time), #reservationTimeButtonsPm button:not(.opened-time)");

    if (targetBtns.length === 0) {
        return; // 토글할 버튼이 없으면 함수 종료
    }

    // 3) 토글 대상 버튼 중 'active' 클래스를 가진 버튼이 있는지 확인합니다.
    const anyActive = Array.from(targetBtns).some(btn => btn.classList.contains("active"));

    // 4) 토글 로직: active 클래스가 하나라도 있으면 모두 해제, 없으면 모두 선택
    if (anyActive) {
        // 이미 일부 또는 전체가 선택된 상태 -> 모두 해제
        selectedTimes = [];
        targetBtns.forEach(btn => {
            btn.classList.remove("active", "btn-primary");
            btn.classList.add("btn-outline-secondary");
            btn.classList.add("rounded-0");
        });
    } else {
        // 아무것도 선택되지 않은 상태 -> 모든 대상 시간 선택
        selectedTimes = [];
        targetBtns.forEach(btn => {
            btn.classList.add("active", "btn-primary");
            btn.classList.remove("btn-outline-secondary");
            selectedTimes.push(btn.textContent.trim());
        });
    }

    // 5) '해당 시간 예약 개방' 버튼의 표시 여부 업데이트
    const openBtn = document.getElementById("submitOpenReservationBtn");
    if (openBtn) {
        openBtn.classList.toggle("d-none", selectedTimes.length === 0);
    }
}


/**
 * 🔴 전체 개방 시간 취소 토글
 * 이미 개방된 시간 버튼만 대상으로 선택/해제를 토글합니다.
 */
function selectAllClosableTimes() {
    // '전체 개방' 모드 초기화
    selectedTimes = [];
    document.getElementById("submitOpenReservationBtn")?.classList.add("d-none");
    document.querySelectorAll(".btn-primary.active")?.forEach(b => {
        b.classList.remove("btn-primary", "active");
        b.classList.add("btn-outline-secondary");
        b.classList.add("rounded-0");
    });

    // 이미 개방된 시간 버튼('btn-secondary.opened-time' 클래스)을 모두 찾습니다.
    const closableBtns = document.querySelectorAll(".btn-secondary.opened-time");
    if (closableBtns.length === 0) {
        return; // 닫을 시간이 없으면 아무 작업도 하지 않음
    }

    // 개방된 버튼 중 하나라도 'btn-danger' 클래스를 가지고 있는지 확인
    const anyDanger = Array.from(closableBtns).some(b => b.classList.contains("btn-danger"));

    const cancelBtn = document.getElementById("cancelReservationOpenBtn");

    // 토글 로직
    if (anyDanger) {
        // 이미 취소 대상이 있으면 -> 모두 해제
        closableBtns.forEach(b => b.classList.remove("btn-danger"));
        closeTargets = [];
        if (cancelBtn) cancelBtn.classList.add("d-none");
    } else {
        // 아무것도 선택 안 됐으면 -> 모두 선택
        closeTargets = [];
        closableBtns.forEach(b => {
            b.classList.add("btn-danger");
            // 버튼의 텍스트 콘텐츠를 가져옵니다 (<s> 태그 제거).
            closeTargets.push(b.textContent.trim());
        });
        if (cancelBtn) cancelBtn.classList.remove("d-none");
    }
}