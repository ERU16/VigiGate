const BASE_URL = "http://localhost:8080";

async function loadVisitors() {
  const response = await fetch(`${BASE_URL}/api/visitors/active`);

  const visitors = await response.json();

  let html = "";

  visitors.forEach((v, index) => {
    let badge = "";

    if (v.riskStatus === "GREEN") badge = '<span class="badge bg-success">GREEN</span>';

    if (v.riskStatus === "YELLOW") badge = '<span class="badge bg-warning">YELLOW</span>';

    if (v.riskStatus === "RED") badge = '<span class="badge bg-danger">RED</span>';

    const photoUrl = `${BASE_URL}/uploads/${v.fotoPath}`;

    const date =
    new Date(v.waktuMasuk);

    const tanggal =
        date.toLocaleDateString(
            "id-ID",
            {
                weekday: "long",
                day: "numeric",
                month: "long",
                year: "numeric"
            }
        );

    const jam =
        date.toLocaleTimeString(
            "id-ID",
            {
                hour: "2-digit",
                minute: "2-digit"
            }
        );

    html += `
    <tr>

        <td>${index + 1}</td>
        
        <td>

            <img
                src="${photoUrl}"
                width="60"
                height="60"
                style="
                    object-fit:cover;
                    border-radius:8px;
                ">

        </td>

        <td>${v.nama}</td>

        <td>${v.nik}</td>

        <td>${v.tujuan}</td>

        <td>
        <div>
            ${tanggal}
            </div>
            <small class="text-muted">
            ${jam}
            </small>
        </td>

        <td>${badge}</td>

        <td>

            <button
                class="btn btn-danger btn-sm"
                onclick="checkout(${v.id})">

                Checkout

            </button>

        </td>

    </tr>
    `;
  });

  document.getElementById("visitorTable").innerHTML = html;
}

async function checkout(id) {
  await fetch(`${BASE_URL}/api/visitors/${id}/checkout`, {
    method: "PUT",
  });

  loadVisitors();
}

async function loadStatistics() {

    const response =
        await fetch(
            `${BASE_URL}/api/visitors/active`
        );

    const visitors =
        await response.json();

    const total =
        visitors.length;

    const green =
        visitors.filter(
            v => v.riskStatus === "GREEN"
        ).length;

    const yellow =
        visitors.filter(
            v => v.riskStatus === "YELLOW"
        ).length;

    const red =
        visitors.filter(
            v => v.riskStatus === "RED"
        ).length;

    document
        .getElementById("totalVisitor")
        .innerText =
        total;

    document
        .getElementById("greenCount")
        .innerText =
        green;

    document
        .getElementById("yellowCount")
        .innerText =
        yellow;

    document
        .getElementById("redCount")
        .innerText =
        red;
}

async function loadSummary() {
  const response = await fetch(`${BASE_URL}/api/report/today`);

  const data = await response.json();

  document.getElementById("summaryBox").innerHTML = `<strong>${data.summary}</strong>`;
}

loadVisitors();
loadStatistics();

setInterval(loadVisitors, 5000);
