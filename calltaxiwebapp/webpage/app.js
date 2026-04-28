async function book() {
  const customerId = Number(document.getElementById("customerId").value);
  const pickup = document.getElementById("pickup").value;
  const drop = document.getElementById("drop").value;
  const pickupTime = Number(document.getElementById("pickupTime").value);

  const res = await fetch("/api/book", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ customerId, pickup, drop, pickupTime })
  });

  const data = await res.json();
  const msg = document.getElementById("msg");

  if (!data.ok) {
    msg.textContent = "❌ " + data.message;
  } else {
    msg.textContent =
      "✅ " + data.message + "\n" +
      "🚕 Taxi-" + data.taxiId + " is allotted\n" +
      "BookingID: " + data.booking.bookingId +
      " | Amount: ₹" + data.booking.amount +
      " | DropTime: " + data.booking.dropTime;
    await loadTaxis();
  }
}

async function loadTaxis() {
  const res = await fetch("/api/taxis");
  const data = await res.json();

  const root = document.getElementById("taxis");
  root.innerHTML = "";

  data.taxis.forEach(t => {
    const div = document.createElement("div");
    div.innerHTML = `
      <h2>Taxi-${t.id} <span class="small">(Point: ${t.point}, FreeTime: ${t.freeTime})</span></h2>
      <div class="small">Total Earnings: ₹${t.totalEarnings}</div>
      <table class="table">
        <thead>
          <tr>
            <th>BookingID</th><th>CustomerID</th><th>From</th><th>To</th>
            <th>PickupTime</th><th>DropTime</th><th>Amount</th>
          </tr>
        </thead>
        <tbody>
          ${t.trips.map(b => `
            <tr>
              <td>${b.bookingId}</td>
              <td>${b.customerId}</td>
              <td>${b.from}</td>
              <td>${b.to}</td>
              <td>${b.pickupTime}</td>
              <td>${b.dropTime}</td>
              <td>₹${b.amount}</td>
            </tr>
          `).join("") || `<tr><td colspan="7" class="small">No trips yet</td></tr>`}
        </tbody>
      </table>
    `;
    root.appendChild(div);
  });
}

loadTaxis();
