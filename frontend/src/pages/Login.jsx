import React from 'react';

const Login = () => {
    const handleLogin = (e) => {
        e.preventDefault();
        window.location.href = '/dashboard';
    };
    return (
        <div data-test-id="login-container" style={{ padding: '50px', textAlign: 'center' }}>
            <h1>Merchant Login</h1>
            <form onSubmit={handleLogin}>
                <input data-test-id="login-email" type="email" placeholder="test@example.com" required />
                <input data-test-id="login-password" type="password" placeholder="password" required />
                <button data-test-id="login-button" type="submit">Login</button>
            </form>
        </div>
    );
};
export default Login;