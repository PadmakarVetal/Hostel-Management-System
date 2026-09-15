document.getElementById("logoutBtn").addEventListener("click", function(){

// Clear login session
localStorage.clear();

// Redirect to login page
window.location.href = "../LoginPages/login.html";

});
