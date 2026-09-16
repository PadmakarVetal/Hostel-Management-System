document.addEventListener("DOMContentLoaded", function(){

const student = JSON.parse(localStorage.getItem("loggedStudent"));

if(!student){
    alert("Please login first");
    window.location.href = "/LoginPages/login.html";
    return;
}

document.getElementById("studentName").value = student.name;
document.getElementById("studentPrn").value = student.prnNumber;
document.getElementById("roomNumber").value = student.roomNumber || "";

});

document.getElementById("submitComplaint").addEventListener("click", function(){

const student = JSON.parse(localStorage.getItem("loggedStudent"));

const type = document.getElementById("complaintType").value;
const desc = document.getElementById("description").value;

if(!type || !desc){
    alert("Fill all fields");
    return;
}

fetch("http://hostel-management-system-gf6l.onrender.com/api/complaints", {
method:"POST",
headers:{
"Content-Type":"application/json"
},
body:JSON.stringify({
studentName: student.name,
studentPrn: student.prnNumber,
roomNumber: student.roomNumber,
complaintType: type,
description: desc
})
})
.then(res=>res.json())
.then(data=>{
document.getElementById("successMsg").classList.remove("d-none");
document.getElementById("description").value="";
})
.catch(err=>{
alert("Error submitting complaint");
});

});
// This for complaint status view

loadMyComplaints();

function loadMyComplaints(){

const student = JSON.parse(localStorage.getItem("loggedStudent"));

fetch("http://hostel-management-system-gf6l.onrender.com/api/complaints/student/" + student.prnNumber)
.then(res => res.json())
.then(data => {

let rows="";

if(data.length==0){
 rows=`<tr><td colspan="4" class="text-center">No complaints</td></tr>`;
}

data.forEach(c => {

rows+=`
<tr>
<td>${c.createdDate}</td>
<td>${c.complaintType}</td>
<td>${c.description}</td>
<td><span class="status ${c.status}">${c.status}</span></td>
</tr>
`;

});

document.getElementById("myComplaintTable").innerHTML=rows;

});

}

// this for complaint view progress pr not
function update(){

const status = document.getElementById("statusSelect").value;
const remarks = document.getElementById("remarks").value;

fetch("http://hostel-management-system-gf6l.onrender.com/api/complaints/" + id, {
method:"PUT",
headers:{
"Content-Type":"application/json"
},
body:JSON.stringify({
status: status,
adminRemarks: remarks
})
})
.then(res=>res.json())
.then(data=>{
alert("Complaint Updated Successfully");
window.location.href="complaintManagementSystem.html";
})
.catch(err=>{
alert("Update failed");
});

}
