import React, { useState, useEffect } from 'react';
import { useSearchParams } from 'react-router-dom';

const Checkout = () => {
    const [searchParams] = useSearchParams();
    const orderId = searchParams.get('order_id');
    // Set a default amount here (e.g., 50000 for ₹500.00) if the fetch fails
    const [order, setOrder] = useState({ amount: 50000, id: orderId || 'Loading...' }); 
    const [view, setView] = useState('methods');

    useEffect(() => {
        if (orderId && orderId !== 'Loading...') {
            // This endpoint must exist in your Java backend to return the order details
            fetch(`http://localhost:8000/api/v1/orders/${orderId}/public`)
                .then(res => res.json())
                .then(data => {
                    if (data.amount) setOrder(data);
                })
                .catch(err => console.error("Order fetch failed"));
        }
    }, [orderId]);

    const handlePaymentSubmit = async (method) => {
        try {
            const response = await fetch('http://localhost:8000/api/v1/payments/public', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({
                    order_id: orderId,
                    amount: order.amount, // <-- ADDED THIS: Sends the money value to Java
                    method: method,
                    vpa: "test@upi",
                    status: "success"
                })
            });

            if (response.ok) {
                setView('success');
            } else {
                alert("Backend failed to save payment. Check Port 8000.");
            }
        } catch (err) {
            console.error("Connection error to Backend");
        }
    };

    return (
        <div data-test-id="checkout-container" style={{ padding: '50px', textAlign: 'center', fontFamily: 'sans-serif' }}>
            <div data-test-id="order-summary" style={{ borderBottom: '1px solid #eee', marginBottom: '20px', paddingBottom: '20px' }}>
                <h1>Complete Payment</h1>
                <p>Amount: <span data-test-id="order-amount">₹{(order.amount / 100).toFixed(2)}</span></p>
                <p>Order ID: <span data-test-id="order-id">{orderId}</span></p>
            </div>

            {view === 'methods' && (
                <div data-test-id="payment-methods">
                    <h3>Select Payment Method</h3>
                    <button data-test-id="method-upi" onClick={() => setView('upi')} style={{ padding: '10px 20px', fontSize: '16px', marginRight: '10px' }}>UPI</button>
                    <button data-test-id="method-card" onClick={() => setView('card')} style={{ padding: '10px 20px', fontSize: '16px' }}>Card</button>
                </div>
            )}

            {view === 'upi' && (
                <div style={{ marginTop: '20px' }}>
                    <h3>UPI Payment</h3>
                    <input data-test-id="vpa-input" placeholder="test@upi" style={{ padding: '10px', width: '200px' }} />
                    <br /><br />
                    <button 
                        data-test-id="pay-button" 
                        onClick={() => handlePaymentSubmit('upi')} 
                        style={{ padding: '10px 30px', backgroundColor: '#28a745', color: 'white', border: 'none', cursor: 'pointer' }}
                    >
                        Pay Now
                    </button>
                </div>
            )}

            {view === 'card' && (
                <div style={{ marginTop: '20px' }}>
                    <h3>Card Payment</h3>
                    <input placeholder="1234 5678 9101 1121" style={{ padding: '10px', width: '250px' }} />
                    <br /><br />
                    <button 
                        onClick={() => handlePaymentSubmit('card')} 
                        style={{ padding: '10px 30px', backgroundColor: '#007bff', color: 'white', border: 'none', cursor: 'pointer' }}
                    >
                        Pay with Card
                    </button>
                </div>
            )}

            {view === 'success' && (
                <div data-test-id="success-state" style={{ color: 'green', marginTop: '40px' }}>
                    <h2 data-test-id="success-message">🎉 Payment Successful!</h2>
                    <p>You can now check your Merchant Dashboard.</p>
                    <button onClick={() => window.location.href = 'http://localhost:3000/dashboard'} style={{ marginTop: '20px', padding: '10px' }}>
                        Go to Dashboard
                    </button>
                </div>
            )}
        </div>
    );
};

export default Checkout;