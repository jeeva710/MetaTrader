// src/components/TradePanel.js
import React, { useState } from "react";
import "../Styles/TradePanel.css";
import axios from "axios";

const TradePanel = ({ onTrade }) => {
  const [symbol, setSymbol] = useState("BTC/USDT");
  const [type, setType] = useState("BUY");
  const [quantity, setQuantity] = useState("");
  const [price, setPrice] = useState("");

  const handleSubmit = async(e) => {
    e.preventDefault();
    if (!quantity) return alert("Please enter both quantity and price");

    const trade = {
      symbol,
      type,
      quantity: parseFloat(quantity),
      price: parseFloat(price)
    };

    try {
      const token = localStorage.getItem("token");
      const response = await axios.post("http://localhost:8090/order", trade, {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      });

      alert("Order placed successfully!");
      setQuantity("");
      setPrice("");
    } catch (error) {
      if (error.response && error.response.data && error.response.data.message) {
        alert(error.response.data.message);
      } else {
        alert("Something went wrong!");
      }
    }
  };

  return (
    <div className="trade-panel">
      <h3>Trade Panel</h3>
      <form onSubmit={handleSubmit}>
        <div>
          <label>Symbol:</label>
          <input type="text" value={symbol} disabled />
        </div>

        <div>
          <label>Type:</label>
          <select value={type} onChange={(e) => setType(e.target.value)}>
            <option value="BUY">Buy</option>
            <option value="SELL">Sell</option>
          </select>
        </div>

        <div>
          <label>Quantity:</label>
          <input
            type="number"
            min="0"
            step="0.01"
            value={quantity}
            onChange={(e) => setQuantity(e.target.value)}
          />

        </div>
        <div>
          <label>Price:</label>
          <input
            type="number"
            value={price}
            onChange={(e) => setPrice(e.target.value)}
          />
        </div>

        <button type="submit">Execute Trade</button>
      </form>
    </div>
  );
};

export default TradePanel;
