const ROOM_API = "http://hostel-management-system-gf6l.onrender.com/api/rooms";
const STUDENT_API = "http://hostel-management-system-gf6l.onrender.com/api/students";

let selectedBed = null;

// get room from URL
const params = new URLSearchParams(window.location.search);
const ROOM = params.get("room");

document.addEventListener("DOMContentLoaded", () => {

    if(!ROOM){
        alert("Room not selected");
        return;
    }

    fetch(`${ROOM_API}/${ROOM}`)
    .then(res=>res.json())
    .then(room=>{

        document.getElementById("roomTitle").innerText =
            "Room " + room.roomNumber;

        document.getElementById("room").value =
            room.roomNumber;

        const beds = document.querySelectorAll("#beds .bed");

        // paint occupied beds
        beds.forEach((bed,index)=>{

            if(index < room.occupiedCount){
                bed.classList.remove("green");
                bed.classList.add("red");
            }
        });
    });
});

// bed click
function selectBed(bed,el){

    if(el.classList.contains("red")){
        alert("Bed already occupied");
        return;
    }

    document.querySelectorAll(".bed").forEach(b=>{
        b.classList.remove("selected");
    });

    el.classList.add("selected");
    selectedBed = bed;

    document.getElementById("bed").value = bed;
    document.getElementById("modal").style.display = "block";
}

function closeModal(){
    document.getElementById("modal").style.display="none";
}

// assign student
function assign(){

    const prn =
        document.getElementById("prn").value;

    if(!prn){
        alert("Enter PRN");
        return;
    }

    fetch(`${STUDENT_API}/${prn}/assign/${ROOM}`,{
        method:"PUT"
    })
    .then(res=>{
        if(!res.ok){
            return res.text().then(err=>{throw err});
        }
        return res.json();
    })
   .then(()=>{

    // count red beds
    const beds = document.querySelectorAll("#beds .bed");
    let occupied = 0;

    beds.forEach(b=>{
        if(b.classList.contains("red")) occupied++;
    });

    occupied++; // newly assigned bed

    // UPDATE ROOM OCCUPANCY IN DB
    fetch(`${ROOM_API}/${ROOM}/occupancy/${occupied}`,{
        method:"PUT"
    });

    document.querySelector(".bed.selected")
        .classList.remove("green");
    document.querySelector(".bed.selected")
        .classList.add("red");

    alert("Student Assigned Successfully");

    closeModal();
});
}
