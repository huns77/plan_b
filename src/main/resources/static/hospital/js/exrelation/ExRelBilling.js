//  선택된 시간 버튼
let selectedTimeBtn = null;

//  캘린더 상태
let currentYear, currentMonth;
let selectedDate; // Date 객체

// ---------------------------------
// DOM 준비되면 initCalendar 호출
// ---------------------------------
window.addEventListener('DOMContentLoaded', initCalendar);

// ----------------------------
// 1) 캘린더 초기화
// ----------------------------
function initCalendar() {
    const today = new Date();
    currentYear  = today.getFullYear();
    currentMonth = today.getMonth();
    selectedDate = today;
    renderCalendar();
    // 최초 시간 로드
    loadAndRenderTimes(toInputValue(selectedDate));

    document.getElementById('prevMonth').addEventListener('click', () => {
        currentMonth--;
        if (currentMonth < 0) {
            currentMonth = 11;
            currentYear--;
        }
        renderCalendar();
    });

    document.getElementById('nextMonth').addEventListener('click', () => {
        currentMonth++;
        if (currentMonth > 11) {
            currentMonth = 0;
            currentYear++;
        }
        renderCalendar();
    });
}

// ----------------------------
// 2) 캘린더 그리기
// ----------------------------
function renderCalendar() {
    const monthYearEl = document.getElementById('monthYear');
    monthYearEl.textContent = `${currentYear}년 ${currentMonth+1}월`;

    const body = document.getElementById('calendarBody');
    body.innerHTML = '';

    // 해당 달 1일의 요일, 마지막 일
    const firstDay = new Date(currentYear, currentMonth, 1).getDay();
    const lastDate = new Date(currentYear, currentMonth+1, 0).getDate();

    let row = document.createElement('tr');
    // 1) 1일 전에 빈 칸 채우기
    for (let i = 0; i < firstDay; i++) {
        row.appendChild(document.createElement('td'));
    }
    // 2) 날짜 채우기
    for (let day = 1; day <= lastDate; day++) {
        if (row.children.length === 7) {
            body.appendChild(row);
            row = document.createElement('tr');
        }
        const cell = document.createElement('td');
        cell.textContent = day;
        cell.classList.add('day-cell');
        // 오늘 / 선택된 날짜 강조
        const thisDate = new Date(currentYear, currentMonth, day);
        if (thisDate.toDateString() === (new Date()).toDateString()) {
            cell.classList.add('fw-bold');
        }
        if (selectedDate.toDateString() === thisDate.toDateString()) {
            cell.classList.add('bg-primary','text-white');
        }
        // 클릭 이벤트: 날짜 선택
        cell.addEventListener('click', () => {
            selectedDate = thisDate;
            renderCalendar();  // 다시 그려서 선택 강조
            loadAndRenderTimes(toInputValue(thisDate));
        });
        row.appendChild(cell);
    }
    // 마지막 주 남은 빈 칸
    while (row.children.length < 7) {
        row.appendChild(document.createElement('td'));
    }
    body.appendChild(row);
}

// ----------------------------
// 3) 서버에서 가능한 시간 가져와 렌더
// ----------------------------
async function loadAndRenderTimes(dateStr) {
    const container = document.getElementById('timeSlots');
    selectedTimeBtn = null;
    container.innerHTML = '';

    try {
        const res   = await fetch(`/api/hosp/student/availableTimes?date=${encodeURIComponent(dateStr)}`);
        if (!res.ok) throw new Error(res.status);
        const times = await res.json();  // ["09:00","09:30",...]
        renderTimeSlots(times, container);
    } catch (err) {
        console.error(err);
        container.innerHTML = '<div class="text-danger">시간 정보를 불러올 수 없습니다.</div>';
    }
}

// ----------------------------
// 4) timeSlots 버튼 렌더링
// ----------------------------
function renderTimeSlots(times, container) {
    container.innerHTML = '';
    if (!times || !times.length) {
        container.innerHTML = '<div class="text-muted">예약 가능한 시간이 없습니다.</div>';
        return;
    }
    times.forEach(time => {
        const col = document.createElement('div');
        col.className = 'col-2';

        const btn = document.createElement('button');
        btn.type        = 'button';
        btn.className   = 'btn btn-outline-primary w-100';
        btn.textContent = time;
        btn.dataset.time = time;

        btn.addEventListener('click', () => {
            if (selectedTimeBtn) {
                selectedTimeBtn.classList.replace('btn-primary', 'btn-outline-primary');
            }
            btn.classList.replace('btn-outline-primary', 'btn-primary');
            selectedTimeBtn = btn;
            console.log('선택된 시간:', time);
        });

        col.appendChild(btn);
        container.appendChild(col);
    });
}

// ----------------------------
// 유틸: Date → "YYYY-MM-DD"
// ----------------------------
function toInputValue(date) {
    const yy = date.getFullYear();
    const mm = String(date.getMonth()+1).padStart(2,'0');
    const dd = String(date.getDate()).padStart(2,'0');
    return `${yy}-${mm}-${dd}`;
}