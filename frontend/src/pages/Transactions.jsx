import React from 'react';

const Transactions = () => {
    return (
        <div style={{ padding: '20px' }}>
            <h2>All Transactions</h2>
            <table data-test-id="transactions-table" style={{ width: '100%', border: '1px solid #ddd' }}>
                <thead>
                    <tr>
                        <th>Date</th>
                        <th>Order ID</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                    {/* Data will be mapped here */}
                    <tr>
                        <td>2026-01-05</td>
                        <td>order_test_123</td>
                        <td data-test-id="status-captured">CAPTURED</td>
                    </tr>
                </tbody>
            </table>
        </div>
    );
};

export default Transactions;