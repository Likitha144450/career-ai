// Base configuration
const API_URL = 'http://localhost:5000/api';

// Utility: Local Storage Management
const Auth = {
    setSession(userData) {
        localStorage.setItem('user', JSON.stringify(userData));
    },
    getSession() {
        const user = localStorage.getItem('user');
        return user ? JSON.parse(user) : null;
    },
    logout() {
        localStorage.removeItem('user');
        window.location.href = 'login.html';
    },
    isAuthenticated() {
        return this.getSession() !== null;
    }
};

// Utility: API ClientWrapper
const apiFetch = async (endpoint, options = {}) => {
    const defaultHeaders = {
        'Content-Type': 'application/json'
    };
    
    // We would add Authorization headers here if using JWT
    
    try {
        const response = await fetch(`${API_URL}${endpoint}`, {
            ...options,
            headers: {
                ...defaultHeaders,
                ...options.headers
            }
        });
        
        const data = await response.json();
        
        if (!response.ok) {
            throw new Error(data.message || 'API request failed');
        }
        
        return data;
    } catch (error) {
        console.error('API Error:', error);
        throw error;
    }
};

// Global UI Initialization
document.addEventListener('DOMContentLoaded', () => {
    // Inject Navbar if empty container exists
    const navContainer = document.getElementById('navbar-container');
    if (navContainer) {
        const user = Auth.getSession();
        
        navContainer.innerHTML = `
            <nav class="navbar">
                <div class="navbar-brand">Career<span style="color:white">AI</span></div>
                <div class="nav-links">
                    ${user ? `
                        <a href="dashboard.html">Dashboard</a>
                        <a href="jobs.html">Find Jobs</a>
                        <a href="chatbot.html">AI Chat</a>
                        <a href="profile.html">Profile</a>
                        <a href="#" id="logout-btn" style="color: var(--danger)">Logout</a>
                    ` : `
                        <a href="index.html">Home</a>
                        <a href="login.html">Login</a>
                    `}
                </div>
            </nav>
        `;
        
        // Setup Logout handler
        const logoutBtn = document.getElementById('logout-btn');
        if (logoutBtn) {
            logoutBtn.addEventListener('click', (e) => {
                e.preventDefault();
                Auth.logout();
            });
        }
    }
});
