// Set new default font family and font color to mimic Bootstrap's default styling
Chart.defaults.global.defaultFontFamily = 'Nunito', '-apple-system,system-ui,BlinkMacSystemFont,"Segoe UI",Roboto,"Helvetica Neue",Arial,sans-serif';
Chart.defaults.global.defaultFontColor = '#858796';

function number_format(number, decimals, dec_point, thousands_sep) {
  // * example: number_format(1234.56, 2, ',', ' ');
  // * return: '1 234,56'
  number = (number + '').replace(',', '').replace(' ', '');
  var n = !isFinite(+number) ? 0 : +number,
    prec = !isFinite(+decimals) ? 0 : Math.abs(decimals),
    sep = (typeof thousands_sep === 'undefined') ? ',' : thousands_sep,
    dec = (typeof dec_point === 'undefined') ? '.' : dec_point,
    s = '',
    toFixedFix = function(n, prec) {
      var k = Math.pow(10, prec);
      return '' + Math.round(n * k) / k;
    };
  // Fix for IE parseFloat(0.55).toFixed(0) = 0;
  s = (prec ? toFixedFix(n, prec) : '' + Math.round(n)).split('.');
  if (s[0].length > 3) {
    s[0] = s[0].replace(/\B(?=(?:\d{3})+(?!\d))/g, sep);
  }
  if ((s[1] || '').length < prec) {
    s[1] = s[1] || '';
    s[1] += new Array(prec - s[1].length + 1).join('0');
  }
  return s.join(dec);
}

fetch('/api/admin/barrierFree/getYearlyRentalStats')
  .then(res => res.json())
  .then(data => {
    const recentData = data.slice(-5); 

    const labels = recentData.map(item => item.year + "년");
    const counts = recentData.map(item => item.count);

    var ctx = document.getElementById("myBarChart");
    var myBarChart = new Chart(ctx, {
      type: 'bar',
      data: {
        labels: labels,
        datasets: [{
          label: "대여 건수", 
          backgroundColor: "#3495ac",
          hoverBackgroundColor: "#287189",
          borderColor: "#3495ac",
          data: counts
        }]
      },
      options: {
        legend: {
            display: false 
        },
        maintainAspectRatio: false,
        layout: {
          padding: { left: 10, right: 25, top: 10, bottom: 0 } 
        },
        scales: {
        xAxes: [{
            gridLines: { display: false, drawBorder: false },
            ticks: { maxTicksLimit: 6 }
        }],
        yAxes: [{
            ticks: {
            beginAtZero: true,
            max: 100,  
            maxTicksLimit: 6,
            padding: 10,
            callback: function(value) {
                return number_format(value) + '건';
            }
            },
            gridLines: {
            color: "rgb(234, 236, 244)",
            drawBorder: false,
            borderDash: [2]
            }
        }]
        },

            plugins: {


            tooltip: {
            backgroundColor: "rgb(255,255,255)",
            bodyColor: "#858796",
            titleColor: '#6e707e',
            titleFont: { size: 14 },
            borderColor: '#dddfeb',
            borderWidth: 1,
            padding: 15,
            displayColors: false,
            callbacks: {
              label: function(tooltipItem) {
                return `${number_format(tooltipItem.raw)}건`;
              }
            }
          }
        }
      }
    });
  });