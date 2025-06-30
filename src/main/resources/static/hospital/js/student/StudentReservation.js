let selectedBtn      = null;
let allReservations  = [];
let availableDates   = [];    // ① 가능한 날짜 리스트
let lastSelectedDate = null;

// 1) 초기 진입
document.addEventListener('DOMContentLoaded', () => {
    initCalendar();
    document.getElementById('reservation')
        .addEventListener('click', onReserveClick);
    document.getElementById('modalConfirm')
        .addEventListener('click', onModalConfirm);
});

// 2) 캘린더 + 데이터 로드
async function initCalendar() {
    await loadAllReservations();
    setupFlatpickr();
}

// 3) 예약 리스트 가져오기
async function loadAllReservations() {
    try {
        const res = await fetch('/api/hosp/std/reservationList');
        allReservations = res.ok ? await res.json() : [];
    } catch {
        allReservations = [];
    }
    // ① API 결과에서 “가능한 날짜”만 뽑기 (중복 제거)
    availableDates = Array.from(new Set(
        allReservations.map(r => r.hospResTimeDetailDto.date)
    ));
}

// 4) Flatpickr 설정
function setupFlatpickr() {
    flatpickr("#calendar", {
        inline:      true,
        locale:      "ko",
        minDate:     "today",
        // ② enable 옵션에 가능한 날짜만
        enable:      availableDates,
        defaultDate: availableDates.length ? availableDates[0] : null,
        onReady:    (_d, dateStr) => {
            // 첫 로드 시에도 가능 날짜면 열기
            if (availableDates.includes(dateStr)) openTimeSection(dateStr);
        },
        onChange:   (_d, dateStr) => {
            // 가능한 날짜가 아니면 아무 동작 안 함
            if (availableDates.includes(dateStr)) {
                openTimeSection(dateStr);
            }
        }
    });
}

// 5) 시간 섹션 열기
function openTimeSection(dateStr) {
    lastSelectedDate = dateStr;
    document.getElementById("timeSection").classList.remove("d-none");
    document.getElementById("reservation").classList.add("d-none");
    document.getElementById("selectedDateLabel").textContent = dateStr;
    renderSlotsFor(dateStr);
}

// 6) 슬롯 렌더
function renderSlotsFor(dateStr) {
    const morn = document.getElementById("morningSlots");
    const aft  = document.getElementById("afternoonSlots");
    morn.innerHTML = ""; aft.innerHTML = ""; selectedBtn = null;

    // ③ 해당 날짜(allReservations 중)만 필터
    const todayRes = allReservations.filter(r =>
        r.hospResTimeDetailDto.date === dateStr
    );
    // 이미 예약된 시간(ts)만 뽑아서 Set
    const reservedSet = new Set(
        todayRes.filter(r => r.stdId !== 0)
            .map(r => r.hospResTimeDetailDto.time.slice(0,5))
    );

    // ④ 가능한 슬롯만 생성
    generateSlots("09:00","11:30", morn, reservedSet, todayRes);
    generateSlots("12:00","17:30", aft,  reservedSet, todayRes);
}

// 7) 슬롯 버튼 생성 (수정: 가능한 슬롯 리스트(todayRes)를 함께 받음)
function generateSlots(from, to, container, reservedSet, todayRes) {
    let [h,m] = from.split(":").map(Number);
    const [h2,m2] = to.split(":").map(Number);

    while (h<h2 || (h===h2 && m<=m2)) {
        const ts = `${String(h).padStart(2,"0")}:${String(m).padStart(2,"0")}`;

        // ⑤ todayRes 중에 이 시간(ts)를 아예 포함하지 않는다면(예: 스케줄 자체가 없으면) 스킵
        const existsInSchedule = todayRes.some(r =>
            r.hospResTimeDetailDto.time.slice(0,5) === ts
        );
        if (!existsInSchedule) {
            m += 30;
            if (m===60){ h++; m=0; }
            continue;
        }

        const col = document.createElement("div"); col.className="col-2";
        const btn = document.createElement("button");
        btn.type="button"; btn.className="btn w-100"; btn.textContent=ts;
        btn.dataset.time = ts;

        if (reservedSet.has(ts)) {
            btn.classList.add("btn-outline-secondary","btn-unavailable");
            btn.disabled = true;
        } else {
            btn.classList.add("btn-outline-primary");
            btn.addEventListener("click", () => {
                const resBtn = document.getElementById("reservation");
                if (selectedBtn === btn) {
                    btn.classList.replace("btn-primary","btn-outline-primary");
                    selectedBtn = null;
                    resBtn.classList.add("d-none");
                    return;
                }
                if (selectedBtn) {
                    selectedBtn.classList.replace("btn-primary","btn-outline-primary");
                }
                btn.classList.replace("btn-outline-primary","btn-primary");
                selectedBtn = btn;
                resBtn.classList.remove("d-none");
            });
        }

        col.appendChild(btn);
        container.appendChild(col);

        m += 30;
        if (m===60){ h++; m=0; }
    }
}

// 9) 예약하기 클릭 → 모달 팝업 or 로그인
async function onReserveClick() {
    if (!lastSelectedDate || !selectedBtn) return;
    if (!await checkSession()) {
        const cur = window.location.pathname + window.location.search;
        alert("로그인이 필요합니다.");
        return window.location.href = `/portal/studentLoginPage?redirectUrl=${encodeURIComponent(cur)}`;
    }

    // 모달에 세팅
    document.getElementById("modalDate").textContent    = lastSelectedDate;
    document.getElementById("modalTime").textContent    = selectedBtn.dataset.time;
    document.getElementById("modalSymptom").value       = "";

    bootstrap.Modal.getOrCreateInstance(
        document.getElementById("modalForStdReservation")
    ).show();
}

// 10) 모달 확인 → 실제 예약 API
async function onModalConfirm() {
    const symptom = document.getElementById("modalSymptom").value.trim();
    if (!symptom) { alert("증상을 입력해주세요."); return; }

    const payload = {
        date: lastSelectedDate,
        time: selectedBtn.dataset.time,
        symptom
    };

    try {
        const res = await fetch('/api/hosp/std/reserve', {
            method:  'POST',
            headers: {'Content-Type':'application/json'},
            body:    JSON.stringify(payload)
        });
        // if (res.status===401) {
        //     const cur = window.location.pathname + window.location.search;
        //     return window.location.href = `/portal/studentLoginPage?redirectUrl=${encodeURIComponent(cur)}`;
        // }
        // if (!res.ok) throw new Error(res.status);

        bootstrap.Modal.getInstance(
            document.getElementById("modalForStdReservation")
        ).hide();
        alert("예약이 완료되었습니다!");
        location.reload();
    } catch(e) {
        console.error(e);
        alert("예약 중 오류가 발생했습니다.");
    }
}

// 11) 세션 검사
async function checkSession() {
    try {
        const r = await fetch('/api/hosp/std/loginInfo');
        return r.ok;
    } catch {
        return false;
    }
}
