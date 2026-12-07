const options = document.getElementById('appointment-options');
const selectedType = document.getElementById('selected-type');
const selectedTime = document.getElementById('selected-time');

function updateSummary() {
    const appointmentType = options.querySelector('[name="appointment-type"]:checked');
    const appointmentTime = options.querySelector('[name="appointment-time"]:checked');

    selectedType.textContent = appointmentType.value;
    selectedTime.textContent = appointmentTime ? appointmentTime.value : 'Choose a time';
}

options.addEventListener('change', updateSummary);
updateSummary();