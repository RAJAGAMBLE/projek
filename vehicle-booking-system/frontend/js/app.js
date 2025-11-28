document.addEventListener("DOMContentLoaded", function() {
    const bookButton = document.getElementById("book-button");
    const paymentButton = document.getElementById("payment-button");
    const historyButton = document.getElementById("history-button");
    const profileButton = document.getElementById("profile-button");

    bookButton.addEventListener("click", function() {
        window.location.href = "booking.html";
    });

    paymentButton.addEventListener("click", function() {
        window.location.href = "payment.html";
    });

    historyButton.addEventListener("click", function() {
        window.location.href = "history.html";
    });

    profileButton.addEventListener("click", function() {
        window.location.href = "profile.html";
    });
});