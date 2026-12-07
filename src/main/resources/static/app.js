const options = document.getElementById('appointment-options');
const selectedType = document.getElementById('selected-type');
const selectedTime = document.getElementById('selected-time');

function updateSummary() {
    const appointmentType = options.querySelector('[name="appointment-type"]:checked');
    const appointmentTime = options.querySelector('[name="appointment-time"]:checked');

    selectedType.textContent = appointmentType.value;
    selectedTime.textContent = appointmentTime ? appointmentTime.value : 'Choose a time';
}

async function loadTimes() {
    const choices = document.getElementById('time-choices');
    const status = document.getElementById('time-status');

    try {
        const response = await fetch('/api/slots');
        if (!response.ok) {
            throw new Error('Could not load appointment times');
        }

        const slots = await response.json();

        for (const time of slots) {
            const label = document.createElement('label');
            label.className = 'choice';

            const input = document.createElement('input');
            input.type = 'radio';
            input.name = 'appointment-time';
            input.value = time;

            label.append(input, ` ${time}`);
            choices.append(label);
        }

        status.textContent = slots.length === 0 ? 'No times available.' : '';
    } catch {
        status.textContent = 'Could not load appointment times. Refresh to try again.';
    }
}

loadTimes();

options.addEventListener('change', updateSummary);
updateSummary();