import React from 'react';

const Success = () => {
    return (
        <div style={{ textAlign: 'center', marginTop: '100px' }}>
            <h1 style={{ color: 'green' }}>Payment Successful!</h1>
            <p data-test-id="payment-status-message">Your transaction has been completed successfully.</p>
            <div style={{ fontSize: '50px' }}>✅</div>
            <button 
                onClick={() => window.location.href = '/'} 
                style={{ marginTop: '20px', padding: '10px' }}
            >
                Return to Merchant
            </button>
        </div>
    );
};

export default Success;