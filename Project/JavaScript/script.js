document.addEventListener('DOMContentLoaded', () => {
    // Fetch and display initial data
    fetch('/api/feedbacks')
        .then((response) => response.json())
        .then((data) => {
            const feedbackList = document.getElementById('feedback-list');
            feedbackList.innerHTML = data.map(feedback => `
                <div class="border-b pb-4">
                    <p class="text-sm text-gray-600">${feedback.role}</p>
                    <p class="text-lg font-semibold">${feedback.name || 'Anonymous'}</p>
                    <p class="text-sm text-gray-600">Teacher: ${feedback.teacher}</p>
                    <p class="text-gray-700">${feedback.feedback}</p>
                </div>
            `).join('');
        });

    // Submit feedback
    const feedbackForm = document.getElementById('feedback-form');
    feedbackForm.addEventListener('submit', (e) => {
        e.preventDefault();
        const formData = new FormData(feedbackForm);
        fetch('/api/submit-feedback', {
            method: 'POST',
            body: JSON.stringify(Object.fromEntries(formData)),
            headers: { 'Content-Type': 'application/json' }
        }).then(response => {
            if (response.ok) alert('Feedback submitted successfully!');
        });
    });
});
