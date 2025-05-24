async function filterFeedback() {
    try {
        const division = document.getElementById('division').value;
        const clientType = document.getElementById('clientType').value;
        const startDate = document.getElementById('startDate').value;
        const endDate = document.getElementById('endDate').value;

        const queryParams = new URLSearchParams({
            divisionOffice: division,
            clientType: clientType,
            startDate: startDate,
            endDate: endDate
        });

        const response = await fetch(`/api/analysis/filter?${queryParams.toString()}`);
        if (!response.ok) throw new Error('Failed to fetch filtered feedback');
        const data = await response.json();

        console.log('Filtered Data:', data);

        // Update the total entries
        document.getElementById('totalEntries').textContent = data.length;

        // Reload other analytics or charts if needed
        loadCategoryChart();
        loadQuestionChart();
    } catch (error) {
        console.error('Error filtering feedback:', error);
    }
}

async function loadAnalytics() {
    try {
        const response = await fetch('/api/analysis/analytics');
        if (!response.ok) throw new Error('Failed to fetch analytics data');
        const data = await response.json();

        // Update the total entries
        document.getElementById('totalEntries').textContent = data.totalEntries;
    } catch (error) {
        console.error('Error loading analytics:', error);
    }
}

async function loadCategoryChart() {
    try {
        const response = await fetch('/api/analysis/average-score-per-category');
        const data = await response.json();

        const labels = Object.keys(data);
        const scores = Object.values(data);

        new Chart(document.getElementById('categoryChart'), {
            type: 'bar',
            data: {
                labels: labels,
                datasets: [{
                    label: 'Average Score',
                    data: scores,
                    backgroundColor: [
                        'rgba(75, 192, 192, 0.2)',
                        'rgba(153, 102, 255, 0.2)',
                        'rgba(255, 159, 64, 0.2)'
                    ],
                    borderColor: [
                        'rgba(75, 192, 192, 1)',
                        'rgba(153, 102, 255, 1)',
                        'rgba(255, 159, 64, 1)'
                    ],
                    borderWidth: 1
                }]
            },
            options: {
                responsive: false,
                maintainAspectRatio: false, // Disable aspect ratio to allow custom sizing
                scales: {
                    y: {
                        beginAtZero: true,
                        max: 5
                    }
                }
            }
        });

        // Set explicit size for the canvas
        const categoryChart = document.getElementById('categoryChart');
        categoryChart.style.width = '800px';
        categoryChart.style.height = '400px';
    } catch (error) {
        console.error('Error loading category chart:', error);
    }
}

async function loadQuestionChart() {
    try {
        const response = await fetch('/api/analysis/average-score-per-question');
        const data = await response.json();

        const questionOrder = [
            "Personnel is/are knowledgeable about the request (information, document, etc.)",
            "Personnel is/are approachable",
            "Personnel is/are courteous to all",
            "Service rendered is accurate",
            "Service provided is complete",
            "Service is delivered promptly",
            "Office is comfortable",
            "Office is adequately furnished"
        ];

        const sortedData = questionOrder.map(question => ({
            question,
            score: data[question] || 0
        }));

        const container = document.getElementById('questionChartsContainer');
        container.innerHTML = '';

        sortedData.forEach(({ question, score }) => {
            const questionLabel = document.createElement('h3');
            questionLabel.textContent = question;
            questionLabel.style.textAlign = 'center';
            questionLabel.style.fontSize = '14px';
            container.appendChild(questionLabel);

            const canvas = document.createElement('canvas');
            canvas.id = `chart-${question.replace(/\s+/g, '-')}`;
            container.appendChild(canvas);

            new Chart(canvas, {
                type: 'bar',
                data: {
                    labels: ['Average Score'],
                    datasets: [{
                        label: 'Score',
                        data: [score],
                        backgroundColor: 'rgba(75, 192, 192, 0.2)',
                        borderColor: 'rgba(75, 192, 192, 1)',
                        borderWidth: 1
                    }]
                },
                options: {
                    responsive: true,
                    maintainAspectRatio: true,
                    indexAxis: 'y',
                    scales: {
                        x: {
                            beginAtZero: true,
                            max: 5
                        }
                    }
                }
            });
        });
    } catch (error) {
        console.error('Error loading question charts:', error);
    }
}

async function loadFeedbackTable() {
    try {
        const response = await fetch('/api/feedback-entries');
        if (!response.ok) throw new Error('Failed to fetch feedback entries');
        const data = await response.json();

        const tableBody = document.getElementById('feedbackTable').querySelector('tbody');
        tableBody.innerHTML = ''; // Clear existing rows

        data.forEach(entry => {
            const row = document.createElement('tr');
            row.innerHTML = `
                <td>${entry.serviceRequested?.text || 'N/A'}</td>
                <td>${entry.suggestion?.text || 'N/A'}</td>
            `;
            tableBody.appendChild(row);
        });
    } catch (error) {
        console.error('Error loading feedback table:', error);
    }
}

async function exportData(format) {
    const response = await fetch(`/api/feedback-analysis/export?format=${format}`);
    const blob = await response.blob();
    const url = window.URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = `feedback.${format}`;
    a.click();
}

// Call necessary functions on page load
document.addEventListener('DOMContentLoaded', () => {
    loadAnalytics();
    loadCategoryChart();
    loadQuestionChart();
    loadFeedbackTable();
});