const validStudents = [
    "STU101",
    "STU102",
    "STU103",
    "STU104",
    "STU105"
];

const markedAttendance = [];

function showMessage(text, type) {

    const message = document.getElementById("message");

    message.innerText = text;

    message.className = "";
    message.classList.add(type);

    message.style.display = "block";
}

function markAttendance() {

    const qrInput = document.getElementById("qrInput");

    const qrCode = qrInput.value.trim();

    const tableBody = document
        .getElementById("attendanceTable")
        .getElementsByTagName("tbody")[0];

    if (qrCode === "") {

        showMessage("Please enter QR Code", "error");
        return;
    }

    if (!validStudents.includes(qrCode)) {

        showMessage("Invalid QR Code", "error");
        return;
    }

    if (markedAttendance.includes(qrCode)) {

        showMessage("Attendance Already Marked", "warning");
        return;
    }

    markedAttendance.push(qrCode);

    const row = tableBody.insertRow();

    row.insertCell(0).innerText = qrCode;

    row.insertCell(1).innerText =
        new Date().toLocaleTimeString();

    row.insertCell(2).innerText = "Present";

    document.getElementById("totalPresent").innerText =
        markedAttendance.length;

    document.getElementById("lastScan").innerText =
        qrCode;

    showMessage(
        "Attendance Marked Successfully",
        "success"
    );

    qrInput.value = "";
}