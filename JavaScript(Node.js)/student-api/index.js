const express = require('express');
const fs = require('fs');
const app = express();
const PORT = 3000;

app.use(express.json());

app.get("/", (req, res) => {
  res.send("Welcome to the Student API!");
});

// Get all students
app.get("/students", (req, res) => {
  const data = JSON.parse(fs.readFileSync('students.json'));
  res.json(data);
});

// Get student by ID
app.get('/students/:id', (req, res) => {
  const data = JSON.parse(fs.readFileSync('students.json'));
  const student = data.find(s => s.id === parseInt(req.params.id));
  if (student) {
    res.json(student);
  } else {
    res.status(404).send("Student not found");
  }
});

// Add a new student
app.post('/students', (req, res) => {
  const data = JSON.parse(fs.readFileSync('students.json'));
  const newStudent = req.body;
  newStudent.id = data.length + 1;
  data.push(newStudent);
  fs.writeFileSync('students.json', JSON.stringify(data, null, 2));
  res.status(201).send("Student added");
});

app.listen(PORT, () => {
  console.log(`Server is running on http://localhost:${PORT}`);
});
