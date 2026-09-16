const ATT_API = "http://hostel-management-system-gf6l.onrender.com/api/attendance";

let attendanceList = [];

// set today date on load
window.onload = () => {
    const today = new Date().toISOString().split("T")[0];
    document.getElementById("attDate").value = today;
    document.getElementById("attDate").disabled = true;
};

// SEARCH ROOM
function searchRoom(){

    const room = document.getElementById("roomInput").value;

    if(!room){
        alert("Enter room number");
        return;
    }

    fetch(`${ATT_API}/room/${room}`)
    .then(res=>res.json())
    .then(list=>{

        attendanceList = list;
        attendanceList.forEach(s=>{
    s.roomNumber = room;
});


        document.getElementById("roomLabel").innerText = room;
        document.getElementById("totalLabel").innerText = list.length;
        document.getElementById("dateLabel").innerText =
            document.getElementById("attDate").value;

        renderTable(list);
    });
}

// RENDER TABLE
function renderTable(list){

    const tbody = document.getElementById("attBody");
    tbody.innerHTML = "";

    list.forEach((s,i)=>{

        tbody.innerHTML += `
        <tr>
            <td>${s.studentPrn}</td>
            <td>${s.studentName}</td>
            <td class="text-center">
                <span class="badge ${s.status==="PRESENT"?"bg-success":"bg-danger"}"
                    onclick="toggle(${i})"
                    style="cursor:pointer">
                    ${s.status}
                </span>
            </td>
        </tr>
        `;
    });
}

// TOGGLE PRESENT/ABSENT
function toggle(i){

    attendanceList[i].status =
        attendanceList[i].status === "PRESENT" ? "ABSENT" : "PRESENT";

    renderTable(attendanceList);
}

// SAVE ATTENDANCE
function saveAttendance(){

    if(attendanceList.length === 0){
        alert("Search room first");
        return;
    }

    fetch(ATT_API,{
        method:"POST",
        headers:{
            "Content-Type":"application/json"
        },
        body:JSON.stringify(attendanceList)
    })
    .then(res=>res.text())
    .then(msg=>{

        document.getElementById("attendanceSuccess")
            .classList.remove("d-none");

        alert("Attendance Saved");
    });
}
