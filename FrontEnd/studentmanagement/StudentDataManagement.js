


const API_URL = "http://hostel-management-system-gf6l.onrender.com/api/students";

let otpVerified = false;

document.addEventListener("DOMContentLoaded", () => {

const form = document.querySelector(".student-form");

// SEND OTP
window.sendOtp = function(){

const email = form.elements["email"].value;

fetch(`http://hostel-management-system-gf6l.onrender.com/api/students/sendMail?email=${email}`,{
method:"POST"
})
.then(r=>r.text())
.then(d=>alert(d));
}

// VERIFY OTP
window.verifyOtp = function(){

const email = form.elements["email"].value.trim();
const otp = document.getElementById("otp").value.trim();

fetch(`${API_URL}/verifyOtp?email=${email}&otp=${otp}`,{
method:"POST"
})
.then(r=>r.text())
.then(d=>{
    alert(d);
    if(d.includes("Verified")){
        otpVerified = true;
    }
});
}

// FORM SUBMIT
form.addEventListener("submit", function (e) {

e.preventDefault();

if(!otpVerified){
alert("Please verify OTP first!");
return;
}

const student = {
prnNumber: form.elements["prn"].value,
name: form.elements["studentName"].value,
course: form.elements["course"].value,
year: Number(form.elements["year"].value),
mobileNumber: form.elements["mobileNumber"].value,
email: form.elements["email"].value,
parentName: form.elements["parentName"].value,
parentMobile: form.elements["parentMobile"].value,
address: form.elements["address"].value
};

fetch(API_URL, {
method: "POST",
headers: {
"Content-Type": "application/json"
},
body: JSON.stringify(student)
})
.then(res => {
if (!res.ok) {
return res.text().then(err => { throw err; });
}
return res.json();
})
.then(data => {

alert(
"Student Added Successfully!\n\n" +
"PRN: " + data.prnNumber + "\n" +
"Name: " + data.name
);

form.reset();
otpVerified=false;

})
.catch(err => {
alert("Error: " + err);
console.error(err);
});

});

});

