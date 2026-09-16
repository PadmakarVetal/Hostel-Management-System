const BASE_URL="http://hostel-management-system-gf6l.onrender.com/api/complaints";

window.onload=loadComplaints;

function loadComplaints(){

fetch(BASE_URL)
.then(res=>res.json())
.then(data=>{

let tbody=document.getElementById("complaintTable");
tbody.innerHTML="";

data.forEach(c=>{

tbody.innerHTML+=`
<tr>
<td>${c.complaintId}</td>
<td>${c.createdDate}</td>
<td>${c.roomNumber}</td>
<td>${c.studentName}</td>
<td>${c.complaintType}</td>
<td><span class="badge ${badge(c.status)}">${c.status}</span></td>
<td>
<button class="btn btn-sm btn-primary" onclick="view(${c.complaintId})">
View
</button>
</td>
</tr>
`;

});

});
}

function badge(s){
if(s=="OPEN") return "bg-danger";
if(s=="IN_PROGRESS") return "bg-warning text-dark";
if(s=="COMPLETED") return "bg-success";
}

function view(id){
 localStorage.setItem("cid", id);
 window.location.href="complaintDetails.html";
}
