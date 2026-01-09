import React, { useState, useEffect } from 'react';

const Dashboard = () => {
    const [transactions, setTransactions] = useState([]);
    const [stats, setStats] = useState({ total: 0, amount: 0, rate: 0 });

    const forceSync = async () => {
        console.log("Attempting to sync with Backend...");
        try {
            // Using the full URL to ensure it hits the Java API on Port 8000
            const response = await fetch('http://localhost:8000/api/v1/payments', {
                method: 'GET',
                headers: {
                    'X-Api-Key': 'key_test_abc123',
                    'X-Api-Secret': 'secret_test_xyz789',
                    'Accept': 'application/json'
                }
            });
            
            if (!response.ok) throw new Error('Backend unreachable');
            
            const data = await response.json();
            console.log("Data received:", data);
            
            setTransactions(data);
            
            // Calculate stats from the live data
            const successful = data.filter(t => t.status === 'success' || t.status === 'CAPTURED');
            const totalAmt = successful.reduce((sum, t) => sum + t.amount, 0);
            
            setStats({
                total: data.length,
                amount: totalAmt / 100, // Convert paise to Rupees
                rate: data.length > 0 ? (successful.length / data.length) * 100 : 0
            });
        } catch (err) {
            console.error("Sync Error: Check if Gateway API is running on 8000");
        }
    };

    useEffect(() => {
        forceSync();
        const interval = setInterval(forceSync, 5000); // Auto-sync every 5 seconds
        return () => clearInterval(interval);
    }, []);

    return (
        <div data-test-id="dashboard" style={{ padding: '30px', fontFamily: 'sans-serif' }}>
            <h2>Merchant Dashboard</h2>
            
            <button 
                onClick={forceSync} 
                style={{ padding: '10px 20px', backgroundColor: '#007bff', color: 'white', border: 'none', borderRadius: '5px', cursor: 'pointer', marginBottom: '20px' }}
            >
                🔄 Force Sync Data
            </button>

            <div data-test-id="api-credentials" style={{ background: '#f8f9fa', padding: '15px', borderRadius: '8px', marginBottom: '20px', border: '1px solid #ddd' }}>
                <p><strong>API Key:</strong> <span data-test-id="api-key">key_test_abc123</span></p>
                <p><strong>API Secret:</strong> <span data-test-id="api-secret">secret_test_xyz789</span></p>
            </div>

            <div data-test-id="stats-container" style={{ display: 'flex', gap: '30px', marginBottom: '30px', fontSize: '18px' }}>
                <div>Total Transactions: <strong data-test-id="total-transactions">{stats.total}</strong></div>
                <div>Total Amount: <strong data-test-id="total-amount">₹{stats.amount.toFixed(2)}</strong></div>
                <div>Success Rate: <strong data-test-id="success-rate">{stats.rate.toFixed(0)}%</strong></div>
            </div>

            <h3>Recent Transactions</h3>
            <table data-test-id="transactions-table" style={{ width: '100%', borderCollapse: 'collapse' }}>
                <thead>
                    <tr style={{ background: '#eee', textAlign: 'left' }}>
                        <th style={{ padding: '12px', border: '1px solid #ddd' }}>Payment ID</th>
                        <th style={{ padding: '12px', border: '1px solid #ddd' }}>Order ID</th>
                        <th style={{ padding: '12px', border: '1px solid #ddd' }}>Amount (Paise)</th>
                        <th style={{ padding: '12px', border: '1px solid #ddd' }}>Status</th>
                    </tr>
                </thead>
                <tbody>
                    {transactions.length === 0 ? (
                        <tr><td colSpan="4" style={{ textAlign: 'center', padding: '20px' }}>No transactions found. Please complete a payment on Port 3001.</td></tr>
                    ) : (
                        transactions.map(t => (
                            <tr key={t.id} data-test-id="transaction-row" style={{ borderBottom: '1px solid #ddd' }}>
                                <td data-test-id="payment-id" style={{ padding: '12px' }}>{t.id}</td>
                                <td data-test-id="order-id" style={{ padding: '12px' }}>{t.order_id}</td>
                                <td data-test-id="amount" style={{ padding: '12px' }}>{t.amount}</td>
                                <td data-test-id="status" style={{ padding: '12px', color: t.status === 'success' ? 'green' : 'black' }}>{t.status.toUpperCase()}</td>
                            </tr>
                        ))
                    )}
                </tbody>
            </table>
        </div>
    );
};

export default Dashboard;