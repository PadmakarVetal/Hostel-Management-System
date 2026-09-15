document.addEventListener("DOMContentLoaded", function () {

    const student = JSON.parse(localStorage.getItem("loggedStudent"));

    if (!student) {
        alert("Please login first");
        window.location.href = "/LoginPages/login.html";
        return;
    }

    document.getElementById("prn").innerText = student.prnNumber;
    document.getElementById("studentName").innerText = student.name;
    document.getElementById("course").innerText = student.course;
    document.getElementById("year").innerText = student.year;
    document.getElementById("email").innerText = student.email;
    document.getElementById("parentName").innerText = student.parentName;
    document.getElementById("parentMobile").innerText = student.parentMobile;
    document.getElementById("address").innerText = student.address;

});

function logout(){
    localStorage.removeItem("loggedStudent");
    window.location.href = "/LoginPages/login.html";
}
