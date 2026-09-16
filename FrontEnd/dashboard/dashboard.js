const BASE="http://hostel-management-system-gf6l.onrender.com/api/dashboard";

window.onload=loadDashboard;

function loadDashboard(){

fetch(`${BASE}/summary`)
.then(r=>r.json())
.then(d=>{
document.getElementById("totalStudents").innerText=d.totalStudents;
document.getElementById("totalRooms").innerText=d.totalRooms;
document.getElementById("pendingComplaints").innerText=d.pendingComplaints;
document.getElementById("feeDue").innerText=d.totalFeeDue;
});

fetch(`${BASE}/recent-complaints`)
.then(r=>r.json())
.then(list=>{

let tbody=document.getElementById("complaintTable");
tbody.innerHTML="";

list.forEach(c=>{

tbody.innerHTML+=`
<tr>
<td>${c.roomNumber}</td>
<td>${c.studentName}</td>
<td>${c.complaintType}</td>

<td>
<span class="badge bg-secondary me-2">${c.status}</span>

<button class="btn btn-sm btn-outline-primary"
onclick="openComplaint(${c.complaintId})">
View
</button>
</td>

</tr>
`;

});

});
}

// function openComplaint(id){
// localStorage.setItem("cid", id);
// window.location.href="../complaint/complaintDetails.html";
// }

function openComplaint(id){
   window.location.href="../complaint/complaintDetails.html?id="+id;
}

// Logout Functionality


document.addEventListener("DOMContentLoaded", function(){

document.querySelectorAll(".logoutBtn").forEach(function(btn){

btn.onclick = function(){

alert("Logged out successfully");

// Clear ALL session info
localStorage.clear();

// redirect to login page
window.location.replace("../LoginPage/LoginPages.html");

};

});

});