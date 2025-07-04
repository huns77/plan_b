// /hospital/js/exrelation/ExRelStatistic.js

window.addEventListener("DOMContentLoaded", () => {
    // 1) 일별 방문자 (7일)
    loadVisitorsTrend(
        7,
        "visitorsThisWeekChart",
        // "spanReservationDate",
        // "spanReservationCountDate"
    );

    // 2) 일별 수납 (7일)
    loadPaymentsTrend(7, "paymentsThisWeekChart");

    // 3) 일별 방문자 (8주간, 56일)
    loadVisitorsTrend(28, "visitors4WeeksChart");

    // 4) 일별 수납 (8주간)
    loadPaymentsTrend(28, "payments4WeeksChart");

    // 5) 월별 방문자 (6개월)
    loadVisitorsMonthlyTrend(6, "visitors6MonthsChart");

    // 6) 월별 수납 (6개월)
    loadPaymentsMonthlyTrend(6, "payments6MonthsChart");
});

/**
 * 일별 방문자 추이 차트 생성
 * @param {number} days          // 조회 기간(일)
 * @param {string} canvasId      // 그릴 <canvas>의 id
 * @param {string} spanDateId    // (선택) 날짜 범위 표시할 <span> id
 * @param {string} spanCountId   // (선택) 총합 건수 표시할 <span> id
 */
function loadVisitorsTrend(days, canvasId, spanDateId, spanCountId) {
    const ctx = document.getElementById(canvasId).getContext("2d");

    // ── 실제 fetch 구문 예시 ──
    /*
    fetch(`/api/hosp/exrelation/stat/visitors/trend?days=${days}`)
      .then(res => res.json())
      .then(data => {
        // data = { labels: [...], reservation: [...], reception: [...] }
        drawVisitorsChart(ctx, data.labels, data.reservation, data.reception);
        if (spanDateId) {
          document.getElementById(spanDateId).innerText =
            `${data.labels[0]} ~ ${data.labels.at(-1)}`;
        }
        if (spanCountId) {
          const total = data.reservation.reduce((a,b)=>a+b,0)
                      + data.reception.reduce((a,b)=>a+b,0);
          document.getElementById(spanCountId).innerText = `${total}건`;
        }
      });
    */

    // ── 임시 더미 데이터 생성 ──
    const labels = [];
    const resv   = [];
    const recv   = [];
    for (let i = days - 1; i >= 0; i--) {
        const d = new Date();
        d.setDate(d.getDate() - i);
        labels.push(`${d.getMonth()+1}/${d.getDate()}`);
        resv.push(Math.floor(Math.random() * 10) + 5);
        recv.push(Math.floor(Math.random() * 10) + 3);
    }

    // 날짜 범위 & 총합 건수 업데이트
    if (spanDateId) {
        document.getElementById(spanDateId).innerText =
            `${labels[0]} ~ ${labels.at(-1)}`;
    }
    if (spanCountId) {
        const total = resv.reduce((a,b)=>a+b,0) + recv.reduce((a,b)=>a+b,0);
        document.getElementById(spanCountId).innerText = `${total}건`;
    }

    drawVisitorsChart(ctx, labels, resv, recv);
}

/**
 * 일별 수납 추이 차트 생성 (Bar + Line, 이중축)
 * @param {number} days
 * @param {string} canvasId
 */
function loadPaymentsTrend(days, canvasId) {
    const ctx = document.getElementById(canvasId).getContext("2d");

    // ── 실제 fetch 구문 예시 ──
    /*
    fetch(`/api/hosp/exrelation/stat/payments/trend?days=${days}`)
      .then(res => res.json())
      .then(data => {
        // data = { labels: [...], amounts: [...], counts: [...] }
        drawPaymentsChart(ctx, data.labels, data.amounts, data.counts);
      });
    */

    // ── 임시 더미 데이터 생성 ──
    const labels = [];
    const amt    = [];
    const cnt    = [];
    for (let i = days - 1; i >= 0; i--) {
        const d = new Date();
        d.setDate(d.getDate() - i);
        labels.push(`${d.getMonth()+1}/${d.getDate()}`);
        amt.push((Math.floor(Math.random() * 10) + 5) * 10000);
        cnt.push(Math.floor(Math.random() * 5) + 1);
    }

    drawPaymentsChart(ctx, labels, amt, cnt);
}

/**
 * 월별 방문자 추이 차트 생성 (Line)
 * @param {number} months
 * @param {string} canvasId
 */
function loadVisitorsMonthlyTrend(months, canvasId) {
    const ctx = document.getElementById(canvasId).getContext("2d");

    // ── 실제 fetch 예시 ──
    /*
    fetch(`/api/hosp/exrelation/stat/visitors/monthly?months=${months}`)
      .then(res => res.json())
      .then(data => {
        // data = { labels: [...], reservation: [...], reception: [...] }
        drawVisitorsChart(ctx, data.labels, data.reservation, data.reception);
      });
    */

    // ── 임시 더미 데이터 생성 ──
    const labels = [];
    const resv   = [];
    const recv   = [];
    const now    = new Date();
    for (let i = months - 1; i >= 0; i--) {
        const d = new Date(now.getFullYear(), now.getMonth() - i, 1);
        labels.push(`${d.getFullYear()}-${String(d.getMonth()+1).padStart(2,'0')}`);
        resv.push(Math.floor(Math.random() * 200) + 50);
        recv.push(Math.floor(Math.random() * 200) + 30);
    }

    drawVisitorsChart(ctx, labels, resv, recv);
}

/**
 * 월별 수납 추이 차트 생성 (Bar + Line, 이중축)
 * @param {number} months
 * @param {string} canvasId
 */
function loadPaymentsMonthlyTrend(months, canvasId) {
    const ctx = document.getElementById(canvasId).getContext("2d");

    // ── 실제 fetch 예시 ──
    /*
    fetch(`/api/hosp/exrelation/stat/payments/monthly?months=${months}`)
      .then(res => res.json())
      .then(data => {
        // data = { labels: [...], amounts: [...], counts: [...] }
        drawPaymentsChart(ctx, data.labels, data.amounts, data.counts);
      });
    */

    // ── 임시 더미 데이터 생성 ──
    const labels = [];
    const amt    = [];
    const cnt    = [];
    const now    = new Date();
    for (let i = months - 1; i >= 0; i--) {
        const d = new Date(now.getFullYear(), now.getMonth() - i, 1);
        labels.push(`${d.getFullYear()}-${String(d.getMonth()+1).padStart(2,'0')}`);
        amt.push((Math.floor(Math.random() * 20) + 5) * 10000);
        cnt.push(Math.floor(Math.random() * 50) + 5);
    }

    drawPaymentsChart(ctx, labels, amt, cnt);
}

/**
 * Chart.js: 방문자 Line Chart 그리기
 */
function drawVisitorsChart(ctx, labels, resvData, recvData) {
    new Chart(ctx, {
        type: "line",
        data: {
            labels,
            datasets: [
                {
                    label: "예약자",
                    data: resvData,
                    tension: 0.3,
                    borderWidth: 2
                },
                {
                    label: "방문 접수자",
                    data: recvData,
                    tension: 0.3,
                    borderWidth: 2
                }
            ]
        },
        options: {
            responsive: true,
            scales: {
                y: { beginAtZero: true }
            }
        }
    });
}

/**
 * Chart.js: 수납 Bar+Line 이중축 Chart 그리기
 */
function drawPaymentsChart(ctx, labels, amtData, cntData) {
    new Chart(ctx, {
        data: {
            labels,
            datasets: [
                {
                    type: "bar",
                    label: "수납 금액",
                    data: amtData,
                    yAxisID: "yAmount"
                },
                {
                    type: "line",
                    label: "건수",
                    data: cntData,
                    tension: 0.3,
                    borderWidth: 2,
                    yAxisID: "yCount"
                }
            ]
        },
        options: {
            responsive: true,
            scales: {
                yAmount: {
                    type: "linear",
                    position: "left",
                    ticks: {
                        callback: value => value.toLocaleString() + "원"
                    }
                },
                yCount: {
                    type: "linear",
                    position: "right",
                    grid: { drawOnChartArea: false }
                }
            }
        }
    });
}