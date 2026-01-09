import React from 'react';

const Failure = () => {
    return (
        <div style={{ textAlign: 'center', marginTop: '100px' }}>
            <h1 style={{ color: 'red' }}>Payment Failed</h1>
            <p data-test-id="error-message">The transaction was declined by the bank.</p>
            <div style={{ fontSize: '50px' }}>❌</div>
            <button 
                onClick={() => window.history.back()} 
                style={{ marginTop: '20px', padding: '10px' }}
            >
                Try Again
            </button>
        </div>
    );
};

export default Failure;