// src/components/OrderHistory.js
import React from "react";
import "../Styles/OrderHistory.css";

const OrderHistory = ({ orders }) => {
  return (
    <div className="order-history">
      <h3>Order History</h3>
      {orders.length === 0 ? (
        <p>No trades yet.</p>
      ) : (
        <table>
          <thead>
            <tr>
              <th>Symbol</th>
              <th>Type</th>
              <th>Quantity</th>
              <th>Status</th>
              <th>Time</th>
            </tr>
          </thead>
          <tbody>
            {orders.map((order, idx) => (
              <tr key={idx}>
                <td>{order.symbol}</td>
                <td>{order.type}</td>
                <td>{order.quantity}</td>
                <td>{order.status || "EXECUTED"}</td>
                <td>{order.timestamp || new Date().toLocaleString()}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
};

export default OrderHistory;
