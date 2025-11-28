// This file contains utility functions for the vehicle booking system frontend.

function showAlert(message) {
    alert(message);
}

function validateForm(form) {
    let isValid = true;
    for (let element of form.elements) {
        if (element.required && !element.value) {
            isValid = false;
            showAlert(`${element.name} is required.`);
            break;
        }
    }
    return isValid;
}

function clearForm(form) {
    form.reset();
}

function formatCurrency(amount) {
    return new Intl.NumberFormat('en-US', {
        style: 'currency',
        currency: 'USD'
    }).format(amount);
}

function toggleLoadingIndicator(isLoading) {
    const loadingIndicator = document.getElementById('loading-indicator');
    if (isLoading) {
        loadingIndicator.style.display = 'block';
    } else {
        loadingIndicator.style.display = 'none';
    } 
}