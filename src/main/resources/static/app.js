const options = document.getElementById('appointment-options');
const selectedType = document.getElementById('selected-type');
const selectedTime = document.getElementById('selected-time');
const bookButton = document.getElementById('book-button');
const bookingStatus = document.getElementById('booking-status');

function updateSummary() {
    const appointmentType = options.querySelector('[name="appointment-type"]:checked');
    const appointmentTime = options.querySelector('[name="appointment-time"]:checked');

    selectedType.textContent = appointmentType
        ? appointmentType.value
        : 'Choose an appointment type';

    selectedTime.textContent = appointmentTime
        ? appointmentTime.dataset.time
        : 'Choose a time';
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

        for (const slot of slots) {
            const label = document.createElement('label');
            label.className = 'choice';

            const input = document.createElement('input');
            input.type = 'radio';
            input.name = 'appointment-time';
            input.value = slot.id;
            input.dataset.time = slot.time;

            label.append(input, ` ${slot.time}`);
            choices.append(label);
        }

        status.textContent = slots.length === 0 ? 'No times available.' : '';
    } catch {
        status.textContent = 'Could not load appointment times. Refresh to try again.';
    }
}

async function bookAppointment() {
    const selectedSlot = options.querySelector('[name="appointment-time"]:checked');

    if (!selectedSlot) {
        bookingStatus.textContent = 'Choose an appointment time first.';
        return;
    }

    const slotId = Number(selectedSlot.value);
    bookButton.disabled = true;
    bookingStatus.textContent = 'Booking your appointment…';

    try {
        const tokenResponse = await fetch('/api/csrf');
        if (!tokenResponse.ok) {
            throw new Error('Could not load the security token');
        }

        const csrf = await tokenResponse.json();

        const response = await fetch('/api/bookings', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
                [csrf.headerName]: csrf.token
            },
            body: JSON.stringify({ slotId })
        });

        if (response.status === 409) {
            bookingStatus.textContent = 'That time has already been booked. Choose another.';
        } else if (response.ok) {
            const bookedSlot = await response.json();
            bookingStatus.textContent = `Demo booking confirmed for ${bookedSlot.time}.`;
        } else {
            throw new Error('Booking request failed');
        }

        selectedSlot.closest('label').remove();
        updateSummary();
    } catch {
        bookingStatus.textContent = 'Could not book the appointment. Please try again.';
    } finally {
        bookButton.disabled = false;
    }
}

options.addEventListener('change', updateSummary);
bookButton.addEventListener('click', bookAppointment);

updateSummary();
loadTimes();