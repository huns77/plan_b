// Set new default font family and font color to mimic Bootstrap's default styling
Chart.defaults.global.defaultFontFamily = 'Nunito', '-apple-system,system-ui,BlinkMacSystemFont,"Segoe UI",Roboto,"Helvetica Neue",Arial,sans-serif';
Chart.defaults.global.defaultFontColor = '#858796';

// chart-pie-demo.js
fetch("/api/admin/barrierFree/getDisabilityTypeRatio")
  .then((res) => res.json())
  .then((data) => {
    const labels = data.map(item => item.disabilityName);  // 장애유형
    const counts = data.map(item => item.rentalCount);   // 대여횟수

    const ctx = document.getElementById("myPieChart").getContext("2d");
    new Chart(ctx, {
      type: 'doughnut',
      data: {
        labels: labels,
        datasets: [{
          data: counts,
  backgroundColor: ['#d6e5fb', '#a9ccf7', '#4a90e2', '#003f8c'],
  hoverBackgroundColor: ['#c2dafc', '#89b8f3', '#3179d6', '#002e6a'],



          hoverBorderColor: "rgba(234, 236, 244, 1)",
        }],
      },
      options: {
        maintainAspectRatio: false,
        tooltips: {
          backgroundColor: "rgb(255,255,255)",
          bodyFontColor: "#858796",
          borderColor: '#dddfeb',
          borderWidth: 1,
          xPadding: 15,
          yPadding: 15,
          displayColors: false,
          caretPadding: 10,
          callbacks: {
          label: function(tooltipItem, data) {
            const dataset = data.datasets[0];
            const total = dataset.data.reduce((acc, val) => acc + val, 0);
            const value = dataset.data[tooltipItem.index];
            const percent = ((value / total) * 100).toFixed(1); // 소수점 한 자리
            const label = data.labels[tooltipItem.index];
            return `${label}: ${percent}% (${value}건)`;
          }
        }

        },
        legend: {
          display: false,
        },
        cutoutPercentage: 80,
      }
    });
  })
  .catch(err => {
    console.error("파이차트 데이터 로딩 실패", err);
  });
