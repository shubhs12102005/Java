const express = require('express');
const bodyParser = require('body-parser');
const app = express();
const db = require('./db');

// Middleware
app.use(bodyParser.json());
app.use(express.static('public')); // Serve frontend files

// API routes
app.get('/api/feedbacks', async (req, res) => {
    const feedbacks = await db.getFeedbacks();
    res.json(feedbacks);
});

app.post('/api/submit-feedback', async (req, res) => {
    const { role, name, teacher, feedback } = req.body;
    if (!feedback) {
        return res.status(400).json({ error: 'Feedback is required' });
    }
    await db.addFeedback({ role, name, teacher, feedback });
    res.status(201).send();
});

// Start the server
const PORT = process.env.PORT || 3000;
app.listen(PORT, () => {
    console.log(`Server is running on http://localhost:${PORT}`);
});
