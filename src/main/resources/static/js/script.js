/**
 * FinPulseInsights - Main JavaScript
 * Contains all client-side functionality
 */

// ==========================================
// SIDEBAR TOGGLE
// ==========================================
function toggleSidebar() {
    const sidebar = document.getElementById('sidebar');
    const mainContent = document.querySelector('.main-content');
    
    if (window.innerWidth <= 992) {
        sidebar.classList.toggle('active');
        mainContent.classList.toggle('sidebar-open');
    } else {
        sidebar.classList.toggle('collapsed');
        mainContent.classList.toggle('expanded');
    }
}

// Close sidebar when clicking outside on mobile
document.addEventListener('click', function(event) {
    const sidebar = document.getElementById('sidebar');
    const toggle = document.querySelector('.sidebar-toggle');
    
    if (window.innerWidth <= 992 && 
        sidebar && 
        !sidebar.contains(event.target) && 
        !toggle.contains(event.target) && 
        sidebar.classList.contains('active')) {
        sidebar.classList.remove('active');
    }
});

// ==========================================
// PASSWORD SHOW/HIDE TOGGLE
// ==========================================
function togglePassword() {
    const passwordInput = document.getElementById('password');
    const toggleIcon = document.getElementById('toggleIcon');
    
    if (passwordInput && toggleIcon) {
        if (passwordInput.type === 'password') {
            passwordInput.type = 'text';
            toggleIcon.classList.remove('bi-eye');
            toggleIcon.classList.add('bi-eye-slash');
        } else {
            passwordInput.type = 'password';
            toggleIcon.classList.remove('bi-eye-slash');
            toggleIcon.classList.add('bi-eye');
        }
    }
}

// ==========================================
// FORM VALIDATION
// ==========================================
// Validate registration form
document.addEventListener('DOMContentLoaded', function() {
    const registerForm = document.querySelector('form[action="/register"]');
    if (registerForm) {
        registerForm.addEventListener('submit', function(e) {
            const password = this.querySelector('input[name="password"]');
            const confirmPassword = this.querySelector('input[name="confirmPassword"]');
            
            if (password && confirmPassword && password.value !== confirmPassword.value) {
                e.preventDefault();
                showAlert('Passwords do not match!', 'danger');
            }
        });
    }
    
    // Password change validation
    const passwordChangeForm = document.querySelector('form[action="/profile/change-password"]');
    if (passwordChangeForm) {
        passwordChangeForm.addEventListener('submit', function(e) {
            const newPass = this.querySelector('input[name="newPassword"]');
            const confirmPass = this.querySelector('input[name="confirmPassword"]');
            
            if (newPass && confirmPass && newPass.value !== confirmPass.value) {
                e.preventDefault();
                showAlert('New passwords do not match!', 'danger');
            }
            
            if (newPass && newPass.value.length < 6) {
                e.preventDefault();
                showAlert('Password must be at least 6 characters!', 'danger');
            }
        });
    }
    
    // Transfer form validation
    const transferForm = document.querySelector('form[action="/transactions/transfer"]');
    if (transferForm) {
        transferForm.addEventListener('submit', function(e) {
            const amount = this.querySelector('input[name="amount"]');
            if (amount && parseFloat(amount.value) <= 0) {
                e.preventDefault();
                showAlert('Amount must be greater than zero!', 'danger');
            }
        });
    }
});

// ==========================================
// ALERT SYSTEM
// ==========================================
function showAlert(message, type = 'success') {
    // Remove existing alerts
    const existingAlerts = document.querySelectorAll('.custom-alert');
    existingAlerts.forEach(alert => alert.remove());
    
    const alertDiv = document.createElement('div');
    alertDiv.className = `alert alert-${type} alert-dismissible fade show custom-alert`;
    alertDiv.innerHTML = `
        <i class="bi ${type === 'success' ? 'bi-check-circle' : 'bi-exclamation-circle'}"></i> 
        ${message}
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    `;
    
    // Insert at the top of the content area
    const contentArea = document.querySelector('.container-fluid.p-4');
    if (contentArea) {
        contentArea.insertBefore(alertDiv, contentArea.firstChild);
    } else {
        document.body.insertBefore(alertDiv, document.body.firstChild);
    }
    
    // Auto dismiss after 5 seconds
    setTimeout(() => {
        if (alertDiv.parentNode) {
            alertDiv.remove();
        }
    }, 5000);
}

// ==========================================
// CONFIRMATION DIALOGS
// ==========================================
function confirmAction(message) {
    return confirm(message || 'Are you sure?');
}

// Add confirmation to all delete forms
document.addEventListener('DOMContentLoaded', function() {
    document.querySelectorAll('form[onsubmit*="confirm"]').forEach(form => {
        form.addEventListener('submit', function(e) {
			            if (!confirm(this.getAttribute('onsubmit').replace("return confirm('", "").replace("')", ""))) {
			                e.preventDefault();
			            }
			        });
			    });
			});

			// ==========================================
			// TABLE SEARCH / FILTER
			// ==========================================
			function filterTable() {
			    const input = document.getElementById('searchUsers');
			    if (!input) return;
			    
			    const filter = input.value.toLowerCase();
			    const table = document.getElementById('usersTable');
			    if (!table) return;
			    
			    const rows = table.getElementsByTagName('tr');
			    
			    for (let i = 1; i < rows.length; i++) {
			        const row = rows[i];
			        let text = '';
			        const cells = row.getElementsByTagName('td');
			        for (let j = 0; j < cells.length; j++) {
			            text += cells[j]?.textContent?.toLowerCase() || '';
			        }
			        
			        row.style.display = text.includes(filter) ? '' : 'none';
			    }
			}

			// ==========================================
			// REAL-TIME CLOCK
			// ==========================================
			function updateClock() {
			    const clockElement = document.getElementById('clock');
			    if (!clockElement) return;
			    
			    const now = new Date();
			    const options = { 
			        year: 'numeric', 
			        month: 'short', 
			        day: 'numeric', 
			        hour: '2-digit', 
			        minute: '2-digit',
			        second: '2-digit'
			    };
			    clockElement.textContent = now.toLocaleDateString('en-US', options);
			}

			// Update clock every second
			setInterval(updateClock, 1000);

			// ==========================================
			// FORMAT CURRENCY
			// ==========================================
			function formatCurrency(amount) {
			    return new Intl.NumberFormat('en-IN', {
			        style: 'currency',
			        currency: 'INR',
			        minimumFractionDigits: 2,
			        maximumFractionDigits: 2
			    }).format(amount);
			}

			// ==========================================
			// AJAX / FETCH UTILITIES
			// ==========================================
			async function fetchData(url, options = {}) {
			    try {
			        const response = await fetch(url, {
			            headers: {
			                'Content-Type': 'application/json',
			                ...options.headers
			            },
			            ...options
			        });
			        
			        if (!response.ok) {
			            throw new Error(`HTTP error! status: ${response.status}`);
			        }
			        
			        return await response.json();
			    } catch (error) {
			        console.error('Fetch error:', error);
			        showAlert('Failed to fetch data. Please try again.', 'danger');
			        return null;
			    }
			}

			// ==========================================
			// ACCOUNT NUMBER COPY
			// ==========================================
			function copyAccountNumber(accountNumber) {
			    navigator.clipboard.writeText(accountNumber).then(() => {
			        showAlert('Account number copied to clipboard!', 'success');
			    }).catch(() => {
			        showAlert('Failed to copy account number', 'danger');
			    });
			}

			// ==========================================
			// TRANSACTION TYPE COLOR
			// ==========================================
			function getTransactionBadgeClass(type) {
			    switch(type) {
			        case 'DEPOSIT': return 'bg-success';
			        case 'WITHDRAWAL': return 'bg-danger';
			        case 'TRANSFER': return 'bg-info';
			        default: return 'bg-secondary';
			    }
			}

			// ==========================================
			// STATUS INDICATOR
			// ==========================================
			function getStatusBadgeClass(status) {
			    switch(status) {
			        case 'ACTIVE': return 'bg-success';
			        case 'INACTIVE': return 'bg-danger';
			        case 'PENDING': return 'bg-warning';
			        case 'COMPLETED': return 'bg-success';
			        case 'FAILED': return 'bg-danger';
			        default: return 'bg-secondary';
			    }
			}

			// ==========================================
			// DASHBOARD CHART INIT (Placeholder)
			// ==========================================
			function initDashboardCharts() {
			    // Chart functionality can be added here using Chart.js or similar library
			    console.log('Dashboard charts initialized');
			}

			// ==========================================
			// TOOLTIP INITIALIZATION
			// ==========================================
			document.addEventListener('DOMContentLoaded', function() {
			    // Initialize Bootstrap tooltips
			    const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
			    tooltipTriggerList.map(function (el) {
			        return new bootstrap.Tooltip(el);
			    });
			    
			    // Update clock on page load
			    updateClock();
			    
			    // Log page view
			    console.log('FinPulseInsights - Page loaded successfully');
			});

			// ==========================================
			// KEYBOARD SHORTCUTS
			// ==========================================
			document.addEventListener('keydown', function(e) {
			    // Ctrl + / to toggle sidebar
			    if (e.ctrlKey && e.key === '/') {
			        e.preventDefault();
			        toggleSidebar();
			    }
			    
			    // Escape to close sidebar on mobile
			    if (e.key === 'Escape') {
			        const sidebar = document.getElementById('sidebar');
			        if (sidebar && window.innerWidth <= 992 && sidebar.classList.contains('active')) {
			            sidebar.classList.remove('active');
			        }
			    }
			});