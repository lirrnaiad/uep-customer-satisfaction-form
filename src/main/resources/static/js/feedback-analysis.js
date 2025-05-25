let categoryChartInstance = null;
let questionChartInstances = [];

async function filterFeedback() {
    try {
        const division = document.getElementById('division').value;
        const clientType = document.getElementById('clientType').value;
        const startDate = document.getElementById('startDate').value;
        const endDate = document.getElementById('endDate').value;

        const filters = {
            divisionOffice: division,
            clientType: clientType, // Empty value will be handled as unfiltered
            startDate: startDate,
            endDate: endDate
        };

        // Fetch and update charts
        const categoryResponse = await fetch(`/api/analysis/average-score-per-category?${new URLSearchParams(filters)}`);
        const categoryData = await categoryResponse.json();
        loadCategoryChart(categoryData);

        const questionResponse = await fetch(`/api/analysis/average-score-per-question?${new URLSearchParams(filters)}`);
        const questionData = await questionResponse.json();
        loadQuestionChart(questionData);

        // Fetch filtered feedback entries for the table
        const feedbackResponse = await fetch(`/api/analysis/filter?${new URLSearchParams(filters)}`);
        const feedbackData = await feedbackResponse.json();

        // Update feedback table and total entries
        loadFeedbackTable(filters);
        document.getElementById('totalEntries').textContent = feedbackData.length;
    } catch (error) {
        console.error('Error filtering feedback:', error);
    }
}

async function resetFilters() {
    try {
        // Clear filter form inputs
        document.getElementById('division').value = '';
        document.getElementById('clientType').value = '';
        document.getElementById('startDate').value = '';
        document.getElementById('endDate').value = '';

        // Fetch and reload all feedback data
        const categoryResponse = await fetch('/api/analysis/average-score-per-category');
        const categoryData = await categoryResponse.json();
        loadCategoryChart(categoryData);

        const questionResponse = await fetch('/api/analysis/average-score-per-question');
        const questionData = await questionResponse.json();
        loadQuestionChart(questionData);

        const filters = {}; // Empty filters to fetch all feedback entries
        const feedbackResponse = await fetch(`/api/analysis/filter?${new URLSearchParams(filters)}`);
        const feedbackData = await feedbackResponse.json();
        loadFeedbackTable(filters); // Reload table with all feedback entries
        document.getElementById('totalEntries').textContent = feedbackData.length;
    } catch (error) {
        console.error('Error resetting filters:', error);
    }
}

async function loadCategoryChart(data) {
    try {
        if (!data || Object.keys(data).length === 0) {
            console.warn('No data available to load category chart.');
            return; // Exit if data is invalid or empty
        }

        const labels = Object.keys(data);
        const scores = Object.values(data);

        // Destroy existing chart instance if it exists
        if (categoryChartInstance) {
            categoryChartInstance.destroy();
            categoryChartInstance = null; // Reset the instance to avoid reuse
        }

        const CANVAS_WIDTH = 800; // Set a fixed width for the canvas
        const CANVAS_HEIGHT = 400; // Set a fixed height for the canvas
        const canvas = document.getElementById('categoryChart');
        canvas.width = CANVAS_WIDTH;
        canvas.height = CANVAS_HEIGHT;

        const ctx = canvas.getContext('2d');
        categoryChartInstance = new Chart(ctx, {
            type: 'bar',
            data: {
                labels: labels,
                datasets: [{
                    label: 'Average Score',
                    data: scores,
                    backgroundColor: 'rgba(75, 192, 192, 0.2)',
                    borderColor: 'rgba(75, 192, 192, 1)',
                    borderWidth: 1
                }]
            },
            options: {
                responsive: false,
                maintainAspectRatio: false,
                scales: {
                    y: {
                        beginAtZero: true,
                        max: 5
                    }
                }
            }
        });
    } catch (error) {
        console.error('Error loading category chart:', error);
    }
}

async function loadQuestionChart(data) {
    try {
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
        container.innerHTML = ''; // Clear existing charts

        // Destroy existing chart instances
        questionChartInstances.forEach(chart => chart.destroy());
        questionChartInstances = [];

        sortedData.forEach(({ question, score }) => {
            const questionLabel = document.createElement('h3');
            questionLabel.textContent = question;
            questionLabel.style.textAlign = 'center';
            questionLabel.style.fontSize = '14px';
            container.appendChild(questionLabel);

            const canvas = document.createElement('canvas');
            canvas.id = `chart-${question.replace(/\s+/g, '-')}`;
            container.appendChild(canvas);

            const chartInstance = new Chart(canvas, {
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

            questionChartInstances.push(chartInstance);
        });
    } catch (error) {
        console.error('Error loading question charts:', error);
    }
}

async function loadFeedbackTable(filters = {}) {
    try {
        const queryParams = new URLSearchParams(filters).toString();
        const response = await fetch(`/api/analysis/filter?${queryParams}`);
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

function exportData(format) {
    const url = `/api/feedback-entries/export/${format}`;
    fetch(url)
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to export data");
            }
            return response.blob();
        })
        .then(blob => {
            const url = window.URL.createObjectURL(blob);
            const a = document.createElement("a");
            a.style.display = "none";
            a.href = url;
            a.download = `feedback.${format}`;
            document.body.appendChild(a);
            a.click();
            a.remove();
            window.URL.revokeObjectURL(url);
        })
        .catch(error => {
            console.error("Error exporting data:", error);
        });
}

document.addEventListener('DOMContentLoaded', async () => {
    try {
        // Fetch and load category chart data
        const categoryResponse = await fetch('/api/analysis/average-score-per-category');
        const categoryData = await categoryResponse.json();
        loadCategoryChart(categoryData);

        // Fetch and load question chart data
        const questionResponse = await fetch('/api/analysis/average-score-per-question');
        const questionData = await questionResponse.json();
        loadQuestionChart(questionData);

        // Fetch and update total entries
        const totalEntriesResponse = await fetch('/api/analysis/all');
        if (!totalEntriesResponse.ok) throw new Error('Failed to fetch total entries');
        const totalEntries = await totalEntriesResponse.json();
        document.getElementById('totalEntries').textContent = totalEntries.length;

        // Load feedback table
        loadFeedbackTable();
    } catch (error) {
        console.error('Error initializing analysis page:', error);
    }
});