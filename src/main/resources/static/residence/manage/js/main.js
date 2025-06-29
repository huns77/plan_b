window.addEventListener("DOMContentLoaded", () => {
    const allScheduleFilters = document.querySelectorAll(".common-schedule-filter");

    const chartMapping = {
        applicationStatusChart: {
            instance: null,
            canvasId: "applicationStatusChart",
            messageSelector: "#applicationStatusChart + .no-data-message"
        },
        applicationPassedChart: {
            instance: null,
            canvasId: "applicationPassedChart",
            messageSelector: "#applicationPassedChart + .no-data-message"
        },
        genderApplicationChart: {
            instance: null,
            canvasId: "genderApplicationChart",
            messageSelector: "#genderApplicationChart + .no-data-message"
        },
        roomTypeCountChart: {
            instance: null,
            canvasId: "roomTypeCountChart",
            messageSelector: "#roomTypeCountChart + .no-data-message"
        },
        buildingRoomCountChart: {
            instance: null,
            canvasId: "buildingRoomCountChart",
            messageSelector: "#buildingRoomCountChart + .no-data-message"
        },
        paymentStatusChart: {
            instance: null,
            canvasId: "paymentStatusChart",
            messageSelector: "#paymentStatusChart + .no-data-message"
        }
    };

    function toggleChartAndMessage(chartKey, hasData) {
        const chartInfo = chartMapping[chartKey];
        const canvas = document.getElementById(chartInfo.canvasId);
        const message = document.querySelector(chartInfo.messageSelector);

        if (hasData) {
            canvas.style.display = "block";
            if (message) {
                message.style.display = "none";
            }
        } else {
            if (chartInfo.instance) {
                chartInfo.instance.destroy(); // 기존 차트 인스턴스 파괴
                chartInfo.instance = null;
            }
            canvas.style.display = "none";
            if (message) {
                message.style.display = "block";
            }
        }
    }

    async function populateScheduleFilters() {
        try {
            const response = await fetch("/api/residence/manage/allSchedules");
            const data = await response.json();
            const schedules = data.result;

            allScheduleFilters.forEach(filterElement => {
                Array.from(filterElement.options).forEach(option => {
                    if (option.value !== "all") {
                        filterElement.removeChild(option);
                    }
                });

                schedules.forEach(schedule => {
                    const option = document.createElement("option");
                    option.value = schedule.id;
                    option.textContent = schedule.name;
                    filterElement.appendChild(option);
                });
            });
        } catch (error) {
            console.error("모집 일정을 가져오는 중 오류 발생:", error);
        }
    }

    async function updateAllStats(scheduleIdParam = null) {
        try {
            const url = scheduleIdParam !== null ? `/api/residence/manage/stats?scheduleId=${scheduleIdParam}` : "/api/residence/manage/stats";
            const response = await fetch(url);
            const data = await response.json();
            const stats = data.result;

            document.getElementById("totalBuildings").innerText = stats.totalBuildings;
            document.getElementById("totalRooms").innerText = stats.totalRooms;
            document.getElementById("cumulativeResidents").innerText = stats.cumulativeResidents;
            document.getElementById("totalApplications").innerText = stats.totalApplications;

            // 차트 데이터 유무 확인 및 처리
            drawApplicationRelatedCharts(stats.applicationStatus, stats.applicationPassed, stats.genderApplications);
            drawRoomStats(stats.roomTypeCounts, stats.buildingRoomCounts);
            drawPaymentChart(stats.paymentStatus);

            // 사용 가능한 방 수는 숫자이므로 직접 갱신하고, 0일 경우 '데이터 없음' 처리
            const availableRoomsElement = document.getElementById("availableRooms");
            const availableRoomsMessage = document.querySelector("#availableRooms + .no-data-message");
            if (stats.availableRooms === 0 && scheduleIdParam !== null) { // 특정 스케줄에만 해당하고 0인 경우
                availableRoomsElement.style.display = "none";
                if (availableRoomsMessage) {
                    availableRoomsMessage.style.display = "block";
                }
                availableRoomsElement.innerText = "0"; // 명시적으로 0으로 설정
            } else if (stats.availableRooms === 0 && scheduleIdParam === null) { // 전체 스케줄에서 0인 경우 (진짜 0인 경우)
                availableRoomsElement.style.display = "block";
                if (availableRoomsMessage) {
                    availableRoomsMessage.style.display = "none";
                }
                availableRoomsElement.innerText = "0";
            } else {
                availableRoomsElement.style.display = "block";
                if (availableRoomsMessage) {
                    availableRoomsMessage.style.display = "none";
                }
                availableRoomsElement.innerText = stats.availableRooms;
            }

            document.getElementById("totalPaidAmount").innerText = stats.totalPaidAmount.toLocaleString() + "원";

        } catch (error) {
            console.error("통계 데이터를 가져오는 중 오류 발생:", error);
            // 오류 발생 시 모든 차트를 숨기고 메시지 표시
            Object.keys(chartMapping).forEach(key => toggleChartAndMessage(key, false));
            // 숫자 요약도 초기화
            document.getElementById("totalBuildings").innerText = "0";
            document.getElementById("totalRooms").innerText = "0";
            document.getElementById("cumulativeResidents").innerText = "0";
            document.getElementById("totalApplications").innerText = "0";
            document.getElementById("availableRooms").innerText = "0";
            document.getElementById("totalPaidAmount").innerText = "0원";

            const availableRoomsElement = document.getElementById("availableRooms");
            const availableRoomsMessage = document.querySelector("#availableRooms + .no-data-message");
            availableRoomsElement.style.display = "none";
            if (availableRoomsMessage) {
                availableRoomsMessage.style.display = "block";
            }
        }
    }

    function drawApplicationRelatedCharts(applicationStatusData, applicationPassedData, genderApplicationData) {
        // 신청 서류 처리 현황
        const hasApplicationStatusData = Object.keys(applicationStatusData).length > 0 && Object.values(applicationStatusData).some(v => v > 0);
        toggleChartAndMessage("applicationStatusChart", hasApplicationStatusData);
        if (hasApplicationStatusData) {
            const ctxApplicationStatus = document.getElementById("applicationStatusChart").getContext("2d");
            if (chartMapping.applicationStatusChart.instance) {
                chartMapping.applicationStatusChart.instance.destroy();
            }
            chartMapping.applicationStatusChart.instance = new Chart(ctxApplicationStatus, {
                type: "pie",
                data: {
                    labels: Object.keys(applicationStatusData),
                    datasets: [{
                        data: Object.values(applicationStatusData),
                        borderWidth: 1
                    }]
                },
                options: {
                    responsive: true,
                    plugins: {
                        legend: {position: "top"},
                        tooltip: {
                            callbacks: {
                                label: function (context) {
                                    let label = context.label || "";
                                    if (label) {
                                        label += ": ";
                                    }
                                    if (context.parsed !== null) {
                                        const total = context.dataset.data.reduce((a, b) => a + b, 0);
                                        const percentage = total === 0 ? 0 : (context.parsed / total * 100).toFixed(1);
                                        label += context.parsed + "건 (" + percentage + "%)";
                                    }
                                    return label;
                                }
                            }
                        }
                    }
                }
            });
        }

        // 최종 신청 결과 현황
        const hasApplicationPassedData = Object.keys(applicationPassedData).length > 0 && Object.values(applicationPassedData).some(v => v > 0);
        toggleChartAndMessage("applicationPassedChart", hasApplicationPassedData);
        if (hasApplicationPassedData) {
            const ctxApplicationPassed = document.getElementById("applicationPassedChart").getContext("2d");
            if (chartMapping.applicationPassedChart.instance) {
                chartMapping.applicationPassedChart.instance.destroy();
            }
            chartMapping.applicationPassedChart.instance = new Chart(ctxApplicationPassed, {
                type: "pie",
                data: {
                    labels: Object.keys(applicationPassedData),
                    datasets: [{
                        data: Object.values(applicationPassedData),
                        borderWidth: 1
                    }]
                },
                options: {
                    responsive: true,
                    plugins: {
                        legend: {position: "top"},
                        tooltip: {
                            callbacks: {
                                label: function (context) {
                                    let label = context.label || "";
                                    if (label) {
                                        label += ": ";
                                    }
                                    if (context.parsed !== null) {
                                        const total = context.dataset.data.reduce((a, b) => a + b, 0);
                                        const percentage = total === 0 ? 0 : (context.parsed / total * 100).toFixed(1);
                                        label += context.parsed + "건 (" + percentage + "%)";
                                    }
                                    return label;
                                }
                            }
                        }
                    }
                }
            });
        }

        // 성별 신청자 현황
        const hasGenderApplicationData = Object.keys(genderApplicationData).length > 0 && (genderApplicationData.M > 0 || genderApplicationData.F > 0);
        toggleChartAndMessage("genderApplicationChart", hasGenderApplicationData);
        if (hasGenderApplicationData) {
            const ctxGenderApplication = document.getElementById("genderApplicationChart").getContext("2d");
            if (chartMapping.genderApplicationChart.instance) {
                chartMapping.genderApplicationChart.instance.destroy();
            }
            chartMapping.genderApplicationChart.instance = new Chart(ctxGenderApplication, {
                type: "bar",
                data: {
                    labels: ["남성", "여성"],
                    datasets: [{
                        label: "신청자 수",
                        data: [genderApplicationData.M || 0, genderApplicationData.F || 0],
                        backgroundColor: [
                            "rgba(54, 162, 235, 0.8)",
                            "rgba(255, 99, 132, 0.8)"
                        ],
                        borderColor: [
                            "rgba(54, 162, 235, 1)",
                            "rgba(255, 99, 132, 1)"
                        ],
                        borderWidth: 1
                    }]
                },
                options: {
                    responsive: true,
                    plugins: {legend: {display: false}},
                    scales: {
                        y: {
                            beginAtZero: true,
                            title: {
                                display: true,
                                text: "신청자 수"
                            }
                        }
                    }
                }
            });
        }
    }

    function drawRoomStats(roomTypeCountsData, buildingRoomCountsData) {
        // 방 종류별 방 개수
        const hasRoomTypeData = roomTypeCountsData.length > 0 && roomTypeCountsData.some(item => item.count > 0);
        toggleChartAndMessage("roomTypeCountChart", hasRoomTypeData);
        if (hasRoomTypeData) {
            const ctxRoomTypeCount = document.getElementById("roomTypeCountChart").getContext("2d");
            if (chartMapping.roomTypeCountChart.instance) {
                chartMapping.roomTypeCountChart.instance.destroy();
            }

            const roomTypeLabels = roomTypeCountsData.map(item => `${item.gender === "M" ? "남성" : "여성"} ${item.capacity}인실`);
            const roomTypeValues = roomTypeCountsData.map(item => item.count);

            chartMapping.roomTypeCountChart.instance = new Chart(ctxRoomTypeCount, {
                type: "bar",
                data: {
                    labels: roomTypeLabels,
                    datasets: [{
                        label: "방 개수",
                        data: roomTypeValues,
                        backgroundColor: "rgba(54, 162, 235, 0.8)",
                        borderColor: "rgba(54, 162, 235, 1)",
                        borderWidth: 1
                    }]
                },
                options: {
                    responsive: true,
                    plugins: {legend: {display: false}},
                    scales: {
                        y: {
                            beginAtZero: true,
                            title: {
                                display: true,
                                text: "방 개수"
                            }
                        }
                    }
                }
            });
        }

        // 건물별 방 개수
        const hasBuildingRoomData = buildingRoomCountsData.length > 0 && buildingRoomCountsData.some(item => item.count > 0);
        toggleChartAndMessage("buildingRoomCountChart", hasBuildingRoomData);
        if (hasBuildingRoomData) {
            const ctxBuildingRoomCount = document.getElementById("buildingRoomCountChart").getContext("2d");
            if (chartMapping.buildingRoomCountChart.instance) {
                chartMapping.buildingRoomCountChart.instance.destroy();
            }

            const buildingLabels = buildingRoomCountsData.map(item => item.buildingName);
            const buildingValues = buildingRoomCountsData.map(item => item.count);

            chartMapping.buildingRoomCountChart.instance = new Chart(ctxBuildingRoomCount, {
                type: "bar",
                data: {
                    labels: buildingLabels,
                    datasets: [{
                        label: "방 개수",
                        data: buildingValues,
                        backgroundColor: "rgba(153, 102, 255, 0.8)",
                        borderColor: "rgba(153, 102, 255, 1)",
                        borderWidth: 1
                    }]
                },
                options: {
                    responsive: true,
                    plugins: {legend: {display: false}},
                    scales: {
                        y: {
                            beginAtZero: true,
                            title: {
                                display: true,
                                text: "방 개수"
                            }
                        }
                    }
                }
            });
        }
    }

    function drawPaymentChart(paymentStatusData) {
        // 생활관비 납부 현황
        const hasPaymentData = Object.keys(paymentStatusData).length > 0 && (paymentStatusData.Y > 0 || paymentStatusData.N > 0);
        toggleChartAndMessage("paymentStatusChart", hasPaymentData);
        if (hasPaymentData) {
            const ctxPaymentStatus = document.getElementById("paymentStatusChart").getContext("2d");
            if (chartMapping.paymentStatusChart.instance) {
                chartMapping.paymentStatusChart.instance.destroy();
            }
            chartMapping.paymentStatusChart.instance = new Chart(ctxPaymentStatus, {
                type: "doughnut",
                data: {
                    labels: ["납부 완료", "미납"],
                    datasets: [{
                        data: [paymentStatusData.Y || 0, paymentStatusData.N || 0],
                        backgroundColor: [
                            "rgba(75, 192, 192, 0.8)",
                            "rgba(255, 99, 132, 0.8)"
                        ],
                        borderColor: [
                            "rgba(75, 192, 192, 1)",
                            "rgba(255, 99, 132, 1)"
                        ],
                        borderWidth: 1
                    }]
                },
                options: {
                    responsive: true,
                    plugins: {
                        legend: {position: "top"},
                        tooltip: {
                            callbacks: {
                                label: function (context) {
                                    let label = context.label || "";
                                    if (label) {
                                        label += ": ";
                                    }
                                    if (context.parsed !== null) {
                                        const total = context.dataset.data.reduce((a, b) => a + b, 0);
                                        const percentage = total === 0 ? 0 : (context.parsed / total * 100).toFixed(1);
                                        label += context.parsed + "건 (" + percentage + "%)";
                                    }
                                    return label;
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    populateScheduleFilters().then(() => {
        updateAllStats(null);
    });

    allScheduleFilters.forEach(filterElement => {
        filterElement.addEventListener("change", function () {
            const selectedValue = this.value;

            allScheduleFilters.forEach(otherFilterElement => {
                otherFilterElement.value = selectedValue;
            });

            updateAllStats(selectedValue === "all" ? null : parseInt(selectedValue));
        });
    });
});