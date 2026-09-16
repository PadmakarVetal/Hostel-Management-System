document.addEventListener("DOMContentLoaded", function () {

    // Radio buttons
    const adminRadio = document.getElementById("admin");
    const studentRadio = document.getElementById("student");

    // Forms
    const adminForm = document.querySelector(".admin-form");
    const studentForm = document.querySelector(".student-form");

    // Safety check
    if (!adminRadio || !studentRadio || !adminForm || !studentForm) {
        console.error("LoginPage.js: Elements not found");
        return;
    }

    // DEFAULT STATE → show admin login
    adminForm.style.display = "block";
    studentForm.style.display = "none";

    // Admin selected
    adminRadio.addEventListener("change", function () {
        if (this.checked) {
            adminForm.style.display = "block";
            studentForm.style.display = "none";
            clearInputs();
        }
    });

    // Student selected
    studentRadio.addEventListener("change", function () {
        if (this.checked) {
            studentForm.style.display = "block";
            adminForm.style.display = "none";
            clearInputs();
        }
    });

    // Clear inputs when switching role
    function clearInputs() {
        document.querySelectorAll(".form-control").forEach(input => {
            input.value = "";
        });
    }

});
  
// This For Admin Login
const adminLoginBtn = document.getElementById("adminLoginBtn");

adminLoginBtn.addEventListener("click", function () {
    const username = document.getElementById("adminUsername").value;
    const password = document.getElementById("adminPassword").value;

    if (username === "techrel" && password === "techrel123") {
        window.location.href = "../dashboard/dashboard.html"; // your admin dashboard
    } else {
        alert("Invalid Admin Credentials");
    }
});

// This For Student Login
// Student Login
const studentLoginBtn = document.getElementById("studentLoginBtn");

if (studentLoginBtn) {
    studentLoginBtn.addEventListener("click", function () {

        const email = document.getElementById("studentUsername").value;
        const password = document.getElementById("studentPassword").value;

        fetch("http://hostel-management-system-gf6l.onrender.com/api/students/student/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                email: email,
                password: password
            })
        })
        .then(response => {
            if (!response.ok) {
                throw new Error("Invalid");
            }
            return response.json();
        })
        .then(data => {
            alert("Student Login Successful");
            localStorage.setItem("loggedStudent", JSON.stringify(data));
            window.location.href = "../StudentsUI/StudentDashboard.html";
        })
        .catch(error => {
            alert("Invalid Student Credentials");
        });

    });
}
