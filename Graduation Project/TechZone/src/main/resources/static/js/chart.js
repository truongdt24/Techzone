// Biểu đồ Doanh thu theo tháng
const monthlyRevenueCtx = document.getElementById('monthlyRevenueChart').getContext('2d');
new Chart(monthlyRevenueCtx, {
    type: 'bar',
    data: {
        labels: ['Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'],
        datasets: [{
            label: 'Revenue ($)',
            data: monthlyRevenueData,
            backgroundColor: 'rgba(54, 162, 235, 0.7)',
            borderColor: 'rgba(54, 162, 235, 1)',
            borderWidth: 1
        }]
    },
    options: {
        responsive: true,
        plugins: {
            legend: { position: 'top' },
            title: { display: true, text: 'Revenue by month' }
        }
    }
});

// Biểu đồ Doanh thu theo năm
const yearlyRevenueCtx = document.getElementById('yearlyRevenueChart').getContext('2d');
new Chart(yearlyRevenueCtx, {
    type: 'line',
    data: {
        labels: ['2024', '2025', '2026', '2027', '2028'],
        datasets: [{
            label: 'Revenue ($)',
            data: yearlyRevenueData,
            borderColor: 'rgba(75, 192, 192, 1)',
            tension: 0.4,
            fill: false
        }]
    },
    options: {
        responsive: true,
        plugins: {
            legend: { position: 'top' },
            title: { display: true, text: 'Revenue by year' }
        }
    }
});

console.log('Monthly Revenue Data:', monthlyRevenueData);
console.log('Yearly Revenue Data:', yearlyRevenueData);