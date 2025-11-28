document.addEventListener("DOMContentLoaded", function() {
    const bookButton = document.getElementById("bookButton");
    const vehicleSelect = document.getElementById("vehicleSelect");
    const customerNameInput = document.getElementById("customerName");
    const orderSummary = document.getElementById("orderSummary");

    bookButton.addEventListener("click", function() {
        const vehicle = vehicleSelect.value;
        const customerName = customerNameInput.value;

        if (vehicle && customerName) {
            orderSummary.innerHTML = `Order Summary:<br>Customer: ${customerName}<br>Vehicle: ${vehicle}`;
        } else {
            alert("Please fill in all fields.");
        }
    });
});