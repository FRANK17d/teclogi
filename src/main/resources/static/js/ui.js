document.addEventListener('DOMContentLoaded', () => {
    const attachRipple = (button) => {
        button.addEventListener('click', (event) => {
            const rect = button.getBoundingClientRect();
            const diameter = Math.max(button.clientWidth, button.clientHeight);
            const radius = diameter / 2;
            const ripple = document.createElement('span');

            ripple.classList.add('ripple');
            ripple.style.width = ripple.style.height = `${diameter}px`;
            ripple.style.left = `${event.clientX - rect.left - radius}px`;
            ripple.style.top = `${event.clientY - rect.top - radius}px`;

            const existing = button.querySelector('.ripple');
            if (existing) {
                existing.remove();
            }

            button.appendChild(ripple);
        });
    };

    document.querySelectorAll('.btn').forEach(attachRipple);

    document.querySelectorAll('[data-close-alert]').forEach((btn) => {
        btn.addEventListener('click', () => {
            const alert = btn.closest('.alert');
            if (!alert) return;
            alert.style.opacity = '0';
            alert.style.transform = 'translateY(-6px)';
            setTimeout(() => alert.remove(), 220);
        });
    });

    const tables = document.querySelectorAll('.data-table');
    tables.forEach((table) => {
        const rows = table.querySelectorAll('tbody tr');
        rows.forEach((row) => {
            row.addEventListener('mouseenter', () => row.classList.add('is-hovered'));
            row.addEventListener('mouseleave', () => row.classList.remove('is-hovered'));
        });
    });
});

