const FEE_API = "http://hostel-management-system-gf6l.onrender.com/api/fees";

let currentReceipt = null;

// SEARCH BY PRN
function searchFee(){

    const prn = document.getElementById("prn").value;

    if(!prn){
        alert("Enter PRN");
        return;
    }

    fetch(`${FEE_API}/student/${prn}`)
    .then(res=>res.json())
    .then(list => {

        if(list.length === 0){
            alert("No fee record found for this PRN");
            return;
        }

        // latest receipt
        const fee = list[list.length-1];
        showFee(fee);
    })
    .catch(err=>{
        alert("Error loading record");
        console.error(err);
    });
}

function showFee(fee){

    currentReceipt = fee.receiptNumber;

    document.getElementById("showPrn").innerText = fee.prnNumber;
    document.getElementById("name").innerText = fee.studentName;
    document.getElementById("room").innerText = fee.roomNumber;
    document.getElementById("total").innerText = fee.totalAmount;
    document.getElementById("paid").innerText = fee.paidAmount;
    document.getElementById("due").innerText = fee.dueAmount;
}

// PAY FEE
function payFee(){

    const amount =
        Number(document.getElementById("payAmount").value);

    // if(!currentReceipt){
    //     alert("Search student first");
    //     return;
    // }

    if(!amount || amount<=0){
        alert("Enter valid amount");
        return;
    }

    const prn = document.getElementById("prn").value;

fetch(`${FEE_API}/pay/prn/${prn}?amount=${amount}`,{

        method:"PUT"
    })
    .then(res=>{
        if(!res.ok){
            return res.text().then(err=>{throw err});
        }
        return res.json();
    })
    .then(fee=>{

        document.getElementById("paid").innerText =
            fee.paidAmount;

        document.getElementById("due").innerText =
            fee.dueAmount;

        // Receipt
        document.getElementById("rNo").innerText =
            fee.receiptNumber;
        document.getElementById("rName").innerText =
            fee.studentName;
        document.getElementById("rPrn").innerText =
            fee.prnNumber;
        document.getElementById("rPaid").innerText =
            amount;
        document.getElementById("rDue").innerText =
            fee.dueAmount;
        document.getElementById("rDate").innerText =
            fee.paymentDate;

        document.getElementById("receiptCard").style.display="block";

        alert("Payment Successful");
    })
    .catch(err=>{
        alert(err);
    });

    // send receipt to backend 

    function sendReceiptToEmail(email){

    const element = document.getElementById("receiptCard");

    html2pdf().from(element).outputPdf('blob')
    .then(function(pdfBlob){

        const formData = new FormData();
        formData.append("file", pdfBlob, "Receipt.pdf");
        formData.append("email", email);

        fetch("http://hostel-management-system-gf6l.onrender.com/api/fees/sendReceipt", {
            method: "POST",
            body: formData
        })
        .then(res => res.text())
        .then(msg => alert(msg))
        .catch(err => console.error(err));

    });
}

}
