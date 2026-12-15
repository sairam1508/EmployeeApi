const API_URL = "/employee";
let isEditMode = false;

// Load employees when page opens
document.addEventListener("DOMContentLoaded", fetchEmployees);

// Handle Create & Update Form Submission
document.getElementById("employee-form").addEventListener("submit", async (e) => {
    e.preventDefault();

    const idValue = Number(document.getElementById("emp-id").value);
    const employeeData = {
        id: idValue,
        name: document.getElementById("name").value,
        department: document.getElementById("department").value
    };

    const method = isEditMode ? "PUT" : "POST";
    const url = isEditMode ? `${API_URL}/${idValue}` : API_URL;

    try {
        const response = await fetch(url, {
            method: method,
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(employeeData)
        });

        const result = await response.json();
        showMessage(result.message, result.status === "SUCCESS");

        if (result.status === "SUCCESS") {
            resetForm();
            fetchEmployees();
        }
    } catch (err) {
        showMessage("Error connecting to server.", false);
    }
});

// GET All Employees
async function fetchEmployees() {
    try {
        const response = await fetch(API_URL);
        const result = await response.json();
        const employees = result.data || [];

        const tbody = document.getElementById("employee-table-body");
        tbody.innerHTML = "";

        employees.forEach(emp => {
            tbody.innerHTML += `
                <tr>
                    <td>${emp.id}</td>
                    <td>${emp.name}</td>
                    <td>${emp.department}</td>
                    <td>
                        <button class="edit-btn" onclick="editEmployee(${emp.id})">Edit</button>
                        <button class="delete-btn" onclick="deleteEmployee(${emp.id})">Delete</button>
                    </td>
                </tr>
            `;
        });
    } catch (err) {
        showMessage("Failed to load employees.", false);
    }
}

// GET Employee by ID to populate form for editing
async function editEmployee(id) {
    try {
        const response = await fetch(`${API_URL}/${id}`);
        const result = await response.json();

        if (result.status === "SUCCESS" && result.data) {
            const emp = result.data;
            isEditMode = true;

            const idInput = document.getElementById("emp-id");
            idInput.value = emp.id;
            idInput.disabled = true; // Lock ID while editing

            document.getElementById("name").value = emp.name;
            document.getElementById("department").value = emp.department;

            document.getElementById("form-title").innerText = "Update Employee";
            document.getElementById("submit-btn").innerText = "Update Employee";
            document.getElementById("cancel-btn").classList.remove("hidden");
        }
    } catch (err) {
        showMessage("Failed to fetch employee details.", false);
    }
}

// DELETE Employee
async function deleteEmployee(id) {
    if (!confirm(`Are you sure you want to delete Employee ID ${id}?`)) return;

    try {
        const response = await fetch(`${API_URL}/${id}`, { method: "DELETE" });
        const result = await response.json();
        showMessage(result.message, result.status === "SUCCESS");
        fetchEmployees();
    } catch (err) {
        showMessage("Failed to delete employee.", false);
    }
}

// Helper: Reset Form back to Create mode
function resetForm() {
    isEditMode = false;
    document.getElementById("employee-form").reset();
    document.getElementById("emp-id").disabled = false;
    document.getElementById("form-title").innerText = "Add New Employee";
    document.getElementById("submit-btn").innerText = "Save Employee";
    document.getElementById("cancel-btn").classList.add("hidden");
}

// Helper: Show ApiResponse Message
function showMessage(msg, isSuccess = true) {
    const msgDiv = document.getElementById("message");
    msgDiv.innerText = msg || "Done";
    msgDiv.className = isSuccess ? "message success" : "message error";
    setTimeout(() => { msgDiv.className = "message"; }, 3000);
}
