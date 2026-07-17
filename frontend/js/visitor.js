const BASE_URL = "http://localhost:8080";

let uploadedFileName = "";

document.getElementById("visitorForm").addEventListener("submit", saveVisitor);

restoreAlert();

async function saveVisitor(event) {
  event.preventDefault();

  clearAlert();

  const formData = new FormData();

  const fotoInput = document.getElementById("foto");
  const fotoFile = fotoInput.files[0];

  if (!fotoFile) {
    showAlert("warning", "Foto wajib diupload sebelum check in.");
    return;
  }

  formData.append("nama", document.getElementById("nama").value);

  formData.append("nik", document.getElementById("nik").value);

  formData.append("tujuan", document.getElementById("tujuan").value);

  formData.append("foto", fotoFile);

  try {
    const response = await fetch(`${BASE_URL}/api/visitors`, {
      method: "POST",
      body: formData,
    });

    const responseText = await response.text();

    let data = null;

    if (responseText) {
      try {
        data = JSON.parse(responseText);
      } catch (error) {
        data = responseText;
      }
    }

    if (!response.ok) {
      const errorMessage = typeof data === "string" && data.trim() ? data : data?.message || "Gagal menyimpan data visitor.";

      throw new Error(errorMessage);
    }

    showAlert("success", "Berhasil Check-in, Silahkan Masuk.");

    document.getElementById("visitorForm").reset();
  } catch (error) {
    showAlert("danger", error.message || "Terjadi kesalahan saat menyimpan data.");
  }
}

function showAlert(type, message) {
  sessionStorage.setItem("visitorAlert", JSON.stringify({ type, message }));

  document.getElementById("alertBox").innerHTML = `
        <div id="visitorAlert" class="alert alert-${type} alert-dismissible fade show" role="alert">
            ${escapeHtml(message)}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    `;

  const alertElement = document.getElementById("visitorAlert");

  if (alertElement) {
    alertElement.addEventListener("closed.bs.alert", clearAlert);
  }
}

function clearAlert() {
  sessionStorage.removeItem("visitorAlert");
  document.getElementById("alertBox").innerHTML = "";
}

function restoreAlert() {
  const storedAlert = sessionStorage.getItem("visitorAlert");

  if (!storedAlert) {
    return;
  }

  try {
    const alertData = JSON.parse(storedAlert);

    if (alertData?.type && alertData?.message) {
      showAlert(alertData.type, alertData.message);
    }
  } catch (error) {
    clearAlert();
  }
}

function escapeHtml(value) {
  return String(value).replaceAll("&", "&amp;").replaceAll("<", "&lt;").replaceAll(">", "&gt;").replaceAll('"', "&quot;").replaceAll("'", "&#39;");
}
