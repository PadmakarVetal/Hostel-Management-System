const ROOM_API = "http://hostel-management-system-gf6l.onrender.com/api/rooms";

// Read floor from URL
const params = new URLSearchParams(window.location.search);
const floorName = params.get("floor") || "GROUND";

// map text floor → backend floor number
const floorMap = {
    GROUND: 0,
    FIRST: 1,
    SECOND: 2
};

document.getElementById("floorTitle").innerText = floorName + " FLOOR";

fetch(`${ROOM_API}/floor/${floorMap[floorName]}`)
.then(res => res.json())
.then(rooms => {

    const container = document.getElementById("rooms");

    let available = 0;
    let occupied = 0;

    let html = "";

    rooms.forEach(room => {

        let bedsHtml = "";

        // build 4 beds
        for(let i=0;i<room.capacity;i++){

            if(i < room.occupiedCount){
                bedsHtml += `<span class="bed red"></span>`;
            }else{
                bedsHtml += `<span class="bed green"></span>`;
            }
        }

        // room color
        let roomColor = room.occupiedCount > 0 ? "red" : "green";

        if(room.occupiedCount > 0) occupied++;
        else available++;

        html += `
        <div class="room ${roomColor}"
             onclick="openRoom(${room.roomNumber})">

            <h4>Room ${room.roomNumber}</h4>
            <div class="beds">${bedsHtml}</div>

        </div>`;
    });

    container.innerHTML = html;

    document.getElementById("available").innerText =
        "Available Rooms: " + available;

    document.getElementById("occupied").innerText =
        "Occupied Rooms: " + occupied;
});

function openRoom(roomNo){
    window.location.href =
        "RoomBooking.html?room=" + roomNo;
}
