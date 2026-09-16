const FEE_API = "http://hostel-management-system-gf6l.onrender.com/api/fees";

window.onload = loadDueStudents;

// SEARCH PRN (TOP TABLE)
function filterTable(){

    const prn = document.getElementById("searchInput").value.trim();

    if(!prn){
        alert("Enter PRN");
        return;
    }

    fetch(`${FEE_API}/student/${prn}`)
    .then(res=>res.json())
    .then(data=>{

        const list = Array.isArray(data) ? data : [data];

        renderSearch(list);
    });
}

// LOAD ALL DUE (BOTTOM TABLE)
function loadDueStudents(){

    fetch(FEE_API)
    .then(res=>res.json())
    .then(list=>{

        const map = {};

        // keep latest fee per PRN
        list.forEach(f=>{
            map[f.prnNumber] = f;
        });

        const unique = Object.values(map);

        const due = unique.filter(f => f.dueAmount > 0);

        renderDue(due);
    });
}


// TOP TABLE
function renderSearch(data){

    const body = document.getElementById("searchBody");
    body.innerHTML = "";

    data.forEach(f=>{

        body.innerHTML += `
            <tr>
                <td>${f.prnNumber}</td>
                <td>${f.studentName}</td>
                <td>${f.roomNumber}</td>
                <td>${f.dueAmount}</td>
            </tr>
        `;
    });
}

// BOTTOM TABLE
function renderDue(data){

    const body = document.getElementById("dueBody");
    body.innerHTML = "";

    if(data.length === 0){
        body.innerHTML =
        `<tr><td colspan="4" class="text-center">No Due Records</td></tr>`;
        return;
    }

    data.forEach(f=>{

        body.innerHTML += `
            <tr>
                <td>${f.prnNumber}</td>
                <td>${f.studentName}</td>
                <td>${f.roomNumber}</td>
                <td>${f.dueAmount}</td>
            </tr>
        `;
    });
}
