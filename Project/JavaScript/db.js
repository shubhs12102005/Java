const sqlite3 = require('sqlite3').verbose();
const db = new sqlite3.Database('./feedback.db');

// Initialize the database
db.serialize(() => {
    db.run(`
        CREATE TABLE IF NOT EXISTS feedbacks (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            role TEXT,
            name TEXT,
            teacher TEXT,
            feedback TEXT
        )
    `);
});

module.exports = {
    getFeedbacks: () => {
        return new Promise((resolve, reject) => {
            db.all('SELECT * FROM feedbacks', (err, rows) => {
                if (err) reject(err);
                resolve(rows);
            });
        });
    },
    addFeedback: ({ role, name, teacher, feedback }) => {
        return new Promise((resolve, reject) => {
            db.run(
                `INSERT INTO feedbacks (role, name, teacher, feedback) VALUES (?, ?, ?, ?)`,
                [role, name, teacher, feedback],
                (err) => {
                    if (err) reject(err);
                    resolve();
                }
            );
        });
    }
};
