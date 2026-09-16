const BASE_URL="http://hostel-management-system-gf6l.onrender.com/api/complaints";
const id = localStorage.getItem("cid");

window.onload = load;

function load(){

if(!id){
 alert("No complaint selected");
 return;
}

fetch(BASE_URL)
.then(res => res.json())
.then(list => {

let c = list.find(x => x.complaintId == id);

if(!c){
 alert("Complaint NOT FOUND");
 return;
}

document.getElementById("cid").innerText = c.complaintId;
document.getElementById("name").innerText = c.studentName;
document.getElementById("prn").innerText = c.studentPrn;
document.getElementById("room").innerText = c.roomNumber;
document.getElementById("type").innerText = c.complaintType;
document.getElementById("date").innerText = c.createdDate;
document.getElementById("desc").innerText = c.description;
document.getElementById("status").innerText = c.status;
document.getElementById("statusSelect").value = c.status;




});
}
function update(){

const status = document.getElementById("statusSelect").value;
const remarks = document.getElementById("remarks").value;

fetch("http://hostel-management-system-gf6l.onrender.com/api/complaints/" + id, {
    method: "PUT",
    headers: {
        "Content-Type": "application/json"
    },
    body: JSON.stringify({
        status: status,
        adminRemarks: remarks,
        handledBy: "Admin"
    })
})
.then(res => {
    if(!res.ok){
        throw new Error("Update failed");
    }
    return res.json();
})
.then(data => {
    alert("Complaint Updated Successfully");
    location.reload();
})
.catch(err => {
    console.error(err);
    alert("Error updating complaint");
});

}
document.getElementById("updateBtn").addEventListener("click", update);


