async function request(path, options = {}) {
    const response = await fetch(apiBase + path, options);

    if (!response.ok) {
        let message = "Ocurrió un error. Intentá de nuevo.";
        try {
            const data = await response.json();
            message = data.mensaje || data.message || message;
        } catch (e) {}
        throw new Error(message);
    }

    const text = await response.text();
    return text ? JSON.parse(text) : null;
}

function listInmuebles() {
    return request("/inmuebles");
}

function getInmueble(id) {
    return request("/inmuebles/" + id);
}

function listZonas() {
    return request("/zonas");
}

function listTipos() {
    return request("/tipos");
}

function createInmueble(formData) {
    return request("/inmuebles", { method: "POST", body: formData });
}

function updateInmueble(id, inmueble) {
    return request("/inmuebles/" + id, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(inmueble)
    });
}
function deleteInmueble(id) {
    return request("/inmuebles/" + id, { method: "DELETE" });
}

async function logout() {
    await fetch("/logout", { method: "POST" });
    window.location.href = "/login";
}