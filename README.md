# 📝 Notes App (Java File I/O)

## 📌 Objective
A simple **Notes Manager App** built in **Java** using **File I/O**.  
It allows users to write and read notes that are saved in a text file (`notes.txt`).

---

## 🛠 Features
- Write a new note (appends to file).
- View all saved notes.
- Uses **FileWriter**, **FileReader**, and **BufferedReader**.
- Handles exceptions gracefully.

---

## 📂 Project Structure
NotesApp/
├── src/
│ └── NotesApp.java
└── README.md

yaml
Copy code

---

## 🚀 How to Run
1. Clone the repository:
   ```bash
   git clone https://github.com/Hindu309/NotesApp.git
   cd NotesApp/src
Compile the Java file:

bash
Copy code
javac NotesApp.java
Run the program:

bash
Copy code
java NotesApp
📖 Sample Output
mathematica
Copy code
===== Notes App =====
1. Write a Note
2. View Notes
3. Exit
Enter your choice: 1
Enter your note: Learn Java File I/O
✅ Note saved successfully.

===== Notes App =====
1. Write a Note
2. View Notes
3. Exit
Enter your choice: 2

📖 Your Notes:
1. Learn Java File I/O
📝 Concepts Covered
FileWriter: Writing data to a file (append mode).

FileReader & BufferedReader: Reading notes line by line.

Exception Handling: try-with-resources, IOException, FileNotFoundException.

Append vs Overwrite: Opened file in append mode (true) to preserve old notes.