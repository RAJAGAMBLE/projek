document.addEventListener("DOMContentLoaded", function() {
    const paymentForm = document.getElementById("payment-form");
    const submitButton = document.getElementById("submit-button");
    const messageBox = document.getElementById("message-box");

    submitButton.addEventListener("click", function(event) {
        event.preventDefault();
        const formData = new FormData(paymentForm);
        const paymentData = {
            amount: formData.get("amount"),
            method: formData.get("method"),
            orderId: formData.get("orderId"),
        };

        fetch("/api/pay", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify(paymentData),
        })
        .then(response => response.json())
        .then(data => {
            if (data.success) {
                messageBox.textContent = "Payment successful!";
                messageBox.style.color = "green";
            } else {
                messageBox.textContent = "Payment failed: " + data.message;
                messageBox.style.color = "red";
            }
        })
        .catch(error => {
            messageBox.textContent = "Error: " + error.message;
            messageBox.style.color = "red";
        });
    });
});