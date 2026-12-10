
import { useEffect, useState } from "react";
import "./App.css";

const API_URL = "http://localhost:8081";

function App() {
  const [customerId, setCustomerId] = useState("1");
  const [recipientId, setRecipientId] = useState("1");
  const [amount, setAmount] = useState("");
  const [transfers, setTransfers] = useState([]);
  const [message, setMessage] = useState("");
  const [loading, setLoading] = useState(false);

  async function loadTransfers() {
    try {
      const response = await fetch(
          `${API_URL}/customers/${customerId}/transfers`
      );

      if (!response.ok) throw new Error("Could not load transfers");

      const data = await response.json();
      setTransfers(data);
    } catch (error) {
      setMessage(error.message);
    }
  }

  useEffect(() => {
    loadTransfers();
  }, [customerId]);

  async function createTransfer(event) {
    event.preventDefault();
    setLoading(true);
    setMessage("");

    try {
      const response = await fetch(`${API_URL}/transfers`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          customerId: Number(customerId),
          recipientId: Number(recipientId),
          amount: Number(amount),
        }),
      });

      const data = await response.json();

      if (!response.ok) {
        throw new Error(data.message || "Transfer creation failed");
      }

      setMessage(`Transfer #${data.id} created successfully.`);
      setAmount("");
      await loadTransfers();
    } catch (error) {
      setMessage(error.message);
    } finally {
      setLoading(false);
    }
  }

  async function cancelTransfer(id) {
    try {
      const response = await fetch(
          `${API_URL}/transfers/${id}/cancel`,
          { method: "PATCH" }
      );

      const data = await response.json();

      if (!response.ok) {
        throw new Error(data.message || "Cancellation failed");
      }

      setMessage(`Transfer #${id} cancelled successfully.`);
      await loadTransfers();
    } catch (error) {
      setMessage(error.message);
    }
  }

  return (
      <main className="container">
        <header>
          <h1>Wiremit Cash Transfers</h1>
          <p>Simple and secure money transfer management</p>
        </header>

        <section className="panel">
          <h2>Create a Transfer</h2>

          <form onSubmit={createTransfer}>
            <label>Customer ID</label>
            <select
                value={customerId}
                onChange={(e) => {
                  setCustomerId(e.target.value);
                  setRecipientId(
                      e.target.value === "1" ? "1" :
                          e.target.value === "2" ? "3" : "4"
                  );
                }}
            >
              <option value="1">John Moyo</option>
              <option value="2">Mary Dube</option>
              <option value="3">Peter Ndlovu</option>
            </select>

            <label>Recipient ID</label>
            <select
                value={recipientId}
                onChange={(e) => setRecipientId(e.target.value)}
            >
              {customerId === "1" && (
                  <>
                    <option value="1">Alice Moyo</option>
                    <option value="2">Brian Moyo</option>
                  </>
              )}
              {customerId === "2" && (
                  <option value="3">Grace Dube</option>
              )}
              {customerId === "3" && (
                  <option value="4">David Ndlovu</option>
              )}
            </select>

            <label>Amount (USD)</label>
            <input
                type="number"
                min="10"
                max="1000"
                step="0.01"
                value={amount}
                onChange={(e) => setAmount(e.target.value)}
                placeholder="Enter amount"
                required
            />

            <button type="submit" disabled={loading}>
              {loading ? "Processing..." : "Create Transfer"}
            </button>
          </form>

          {message && <p className="message">{message}</p>}
        </section>

        <section className="panel">
          <h2>Transfer History</h2>

          <button onClick={loadTransfers}>Refresh Transfers</button>

          <div className="table-wrapper">
            <table>
              <thead>
              <tr>
                <th>ID</th>
                <th>Amount</th>
                <th>Fee</th>
                <th>Total</th>
                <th>Status</th>
                <th>Action</th>
              </tr>
              </thead>
              <tbody>
              {transfers.map((transfer) => (
                  <tr key={transfer.id}>
                    <td>{transfer.id}</td>
                    <td>${transfer.amount}</td>
                    <td>${transfer.fee}</td>
                    <td>${transfer.total}</td>
                    <td>{transfer.status}</td>
                    <td>
                      {transfer.status === "PENDING" && (
                          <button
                              className="cancel-button"
                              onClick={() => cancelTransfer(transfer.id)}
                          >
                            Cancel
                          </button>
                      )}
                    </td>
                  </tr>
              ))}
              {transfers.length === 0 && (
                  <tr>
                    <td colSpan="6">No transfers found.</td>
                  </tr>
              )}
              </tbody>
            </table>
          </div>
        </section>
      </main>
  );
}

export default App;
