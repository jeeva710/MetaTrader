// src/pages/Dashboard.js
import React, { useEffect, useState } from "react";
import axios from "axios";
import '../Styles/Dashboard.css'; // optional styling
import TradePanel from "../Components/TradePanel";
import OrderHistory from "../Components/OrderHistory";

const Dashboard = () => {
  const [price, setPrice] = useState(null);

  useEffect(() => {
    const fetchPrice = async () => {
      try {
        const response = await axios.get(
          "https://api.coingecko.com/api/v3/simple/price?ids=bitcoin&vs_currencies=usd"
        );
        const btcPrice = response.data.bitcoin.usd;
        setPrice(btcPrice);
      } catch (error) {
        console.error("Failed to fetch BTC price", error);
      }
    };

    fetchPrice();
    const interval = setInterval(fetchPrice, 5000); 

    return () => clearInterval(interval);
  }, []);

//    const handleTrade = (trade) => {
//     console.log("Executed Trade:", trade);
//     // TODO: send this to backend
//   };
  const [orders, setOrders] = useState([]);

  const handleTrade = (trade) => {
    const newOrder = {
      ...trade,
      status: "EXECUTED",
      timestamp: new Date().toLocaleString(),
    };
    setOrders([...orders, newOrder]);
  };

  return (
    <div className="dashboard">
      <h2>Dashboard</h2>

      <div className="price-feed">
        <h3>BTC/USDT Live Price</h3>
        <p>{price ? `$${price}` : "Loading..."}</p>
      </div>
      <TradePanel onTrade={handleTrade} />
      <OrderHistory orders={orders} />
    </div>
  );
};

export default Dashboard;
