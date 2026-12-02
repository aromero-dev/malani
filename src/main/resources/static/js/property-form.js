let currentId = null;
let zonas = [];
let tipos = [];

async function openForm(inmueble) {
    try {
        await loadOptions();
    } catch (error) {
        showNotice(error.message, "error");
        return;
    }

    const title = document.querySelector("#form-view .title-main");

    if (inmueble) {
        currentId = inmueble.id;
        title.textContent = "Editar inmueble";
        fillForm(inmueble);
        document.getElementById("photo-fields").hidden = true;
    } else {
        currentId = null;
        title.textContent = "Nuevo inmueble";
        clearForm();
        document.getElementById("photo-fields").hidden = false;
    }

    showFormView();
    document.getElementById("titulo").focus();
}

async function loadOptions() {
    if (zonas.length > 0 && tipos.length > 0) return;

    [zonas, tipos] = await Promise.all([listZonas(), listTipos()]);

    fillSelect("zona_id", zonas, "Elegí una zona");
    fillSelect("tipo_id", tipos, "Elegí un tipo");
}

function fillSelect(selectId, lista, placeholder) {
    const select = document.getElementById(selectId);
    select.innerHTML = "";

    const first = document.createElement("option");
    first.value = "";
    first.textContent = placeholder;
    select.appendChild(first);

    lista.forEach(item => {
        const option = document.createElement("option");
        option.value = item.id;
        option.textContent = item.nombre;
        select.appendChild(option);
    });
}

function fillForm(inmueble) {
    clearForm();

    document.getElementById("titulo").value = inmueble.titulo;
    document.getElementById("descripcion").value = inmueble.descripcion;
    document.getElementById("direccion").value = inmueble.direccion;
    document.getElementById("zona_id").value = inmueble.zonaId;
    document.getElementById("tipo_id").value = inmueble.tipoId;

    if (inmueble.precioVenta != null) {
        document.getElementById("sale-checkbox").checked = true;
        document.getElementById("precio_venta").value = inmueble.precioVenta;
        document.getElementById("moneda_venta").value = inmueble.monedaVenta;
    }

    if (inmueble.precioAlquiler != null) {
        document.getElementById("rent-checkbox").checked = true;
        document.getElementById("precio_alquiler").value = inmueble.precioAlquiler;
        document.getElementById("moneda_alquiler").value = inmueble.monedaAlquiler;
    }

    togglePriceFields();
}

function clearForm() {
    document.getElementById("property-form").reset();
    document.getElementById("photo-counter").textContent = "0 de " + maxFotos + " fotos";
    togglePriceFields();
}

function togglePriceFields() {
    document.getElementById("sale-fields").hidden = !document.getElementById("sale-checkbox").checked;
    document.getElementById("rent-fields").hidden = !document.getElementById("rent-checkbox").checked;
}

function onPhotosChange() {
    const input = document.getElementById("photo-input");
    const counter = document.getElementById("photo-counter");
    const files = Array.from(input.files);
    const maxBytes = 10 * 1024 * 1024;

    let error = "";

    if (files.length > maxFotos) {
        error = "Podés subir hasta " + maxFotos + " fotos.";
    } else if (files.some(file => file.type !== "image/jpeg" && file.type !== "image/png")) {
        error = "Las fotos tienen que ser JPG o PNG.";
    } else if (files.some(file => file.size > maxBytes)) {
        error = "Cada foto puede pesar hasta 10 MB.";
    }

    if (error) {
        input.value = "";
        showNotice(error, "error");
    }

    counter.textContent = input.files.length + " de " + maxFotos + " fotos";
}

function validateForm() {
    const titulo = document.getElementById("titulo").value.trim();
    const descripcion = document.getElementById("descripcion").value.trim();
    const direccion = document.getElementById("direccion").value.trim();
    const enVenta = document.getElementById("sale-checkbox").checked;
    const enAlquiler = document.getElementById("rent-checkbox").checked;

    if (!titulo) return "Falta el título.";
    if (titulo.length > 100) return "El título puede tener hasta 100 caracteres.";
    if (!descripcion) return "Falta la descripción.";
    if (descripcion.length > 700) return "La descripción puede tener hasta 700 caracteres.";
    if (!direccion) return "Falta la dirección.";
    if (direccion.length > 100) return "La dirección puede tener hasta 100 caracteres.";
    if (!document.getElementById("zona_id").value) return "Elegí una zona.";
    if (!document.getElementById("tipo_id").value) return "Elegí un tipo de inmueble.";
    if (!enVenta && !enAlquiler) return "Marcá si está en venta, en alquiler o las dos.";

    if (enVenta && !(Number(document.getElementById("precio_venta").value) > 0)) {
        return "El precio de venta tiene que ser mayor que cero.";
    }
    if (enAlquiler && !(Number(document.getElementById("precio_alquiler").value) > 0)) {
        return "El precio de alquiler tiene que ser mayor que cero.";
    }

    return "";
}

function onSaveClick() {
    const error = validateForm();

    if (error) {
        showNotice(error, "error");
        return;
    }

    const mensaje = currentId ? "¿Querés guardar los cambios?" : "¿Querés guardar el nuevo inmueble?";
    askConfirm(mensaje, submitForm);
}

function buildInmuebleJson() {
    const enVenta = document.getElementById("sale-checkbox").checked;
    const enAlquiler = document.getElementById("rent-checkbox").checked;

    return {
        titulo: document.getElementById("titulo").value.trim(),
        descripcion: document.getElementById("descripcion").value.trim(),
        direccion: document.getElementById("direccion").value.trim(),
        zonaId: Number(document.getElementById("zona_id").value),
        tipoId: Number(document.getElementById("tipo_id").value),
        precioVenta: enVenta ? document.getElementById("precio_venta").value : null,
        monedaVenta: enVenta ? document.getElementById("moneda_venta").value : null,
        precioAlquiler: enAlquiler ? document.getElementById("precio_alquiler").value : null,
        monedaAlquiler: enAlquiler ? document.getElementById("moneda_alquiler").value : null
    };
}

function buildFormData() {
    const formData = new FormData();
    const inmueble = buildInmuebleJson();

    Object.entries(inmueble).forEach(([key, value]) => {
        if (value !== null) formData.append(key, value);
    });

    Array.from(document.getElementById("photo-input").files).forEach(file => {
        formData.append("fotos", file);
    });

    return formData;
}

async function submitForm() {
    const saveButton = document.getElementById("save-button");
    saveButton.disabled = true;

    try {
        if (currentId) {
            await updateInmueble(currentId, buildInmuebleJson());
        } else {
            await createInmueble(buildFormData());
        }

        showNotice("Inmueble guardado", "success");
        showListView();
        refreshList();
    } catch (error) {
        showNotice(error.message, "error");
    } finally {
        saveButton.disabled = false;
    }
}

function onCancelClick() {
    showListView();
}

document.addEventListener("DOMContentLoaded", () => {
    document.getElementById("sale-checkbox").addEventListener("change", togglePriceFields);
    document.getElementById("rent-checkbox").addEventListener("change", togglePriceFields);
    document.getElementById("photo-input").addEventListener("change", onPhotosChange);
    document.getElementById("save-button").addEventListener("click", onSaveClick);
    document.getElementById("cancel-button").addEventListener("click", onCancelClick);
});