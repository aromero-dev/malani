let inmuebles = [];
let zonas = [];
let tipos = [];
let currentInmueble = null;
let currentPhotoIndex = 0;

async function initProperties() {
    const grid = document.getElementById("property-grid");
    const loading = document.getElementById("loading-message");
    const empty = document.getElementById("property-empty");

    try {
        [inmuebles, zonas, tipos] = await Promise.all([listInmuebles(), listZonas(), listTipos()]);
        loading.hidden = true;

        if (inmuebles.length === 0) {
            empty.hidden = false;
            return;
        }

        inmuebles.forEach(inmueble => grid.appendChild(buildCard(inmueble)));
    } catch (error) {
        loading.hidden = true;
        showNotice(error.message, "error");
    }
}

function getNombre(lista, id) {
    const item = lista.find(elemento => elemento.id === id);
    return item ? item.nombre : "";
}

function formatPrecio(monto, moneda) {
    return moneda + " " + Number(monto).toLocaleString("es-AR", { maximumFractionDigits: 0 });
}

function addText(parent, tag, className, text) {
    const element = document.createElement(tag);
    element.className = className;
    element.textContent = text;
    parent.appendChild(element);
    return element;
}

function buildCard(inmueble) {
    const card = document.createElement("article");
    card.className = "property-card";
    card.tabIndex = 0;

    if (inmueble.fotos && inmueble.fotos.length > 0) {
        const img = document.createElement("img");
        img.src = fotosRuta + inmueble.fotos[0].archivo;
        img.alt = inmueble.titulo;
        img.loading = "lazy";
        card.appendChild(img);
    } else {
        const emptyPhoto = document.createElement("div");
        emptyPhoto.className = "property-photo-empty";
        card.appendChild(emptyPhoto);
    }

    addText(card, "p", "property-zone", getNombre(zonas, inmueble.zonaId));
    addText(card, "p", "property-type", getNombre(tipos, inmueble.tipoId));
    addText(card, "h3", "property-title", inmueble.titulo);

    if (inmueble.precioVenta) {
        addText(card, "p", "sale-price", "Venta: " + formatPrecio(inmueble.precioVenta, inmueble.monedaVenta));
    }
    if (inmueble.precioAlquiler) {
        addText(card, "p", "rent-price", "Alquiler: " + formatPrecio(inmueble.precioAlquiler, inmueble.monedaAlquiler));
    }

    card.addEventListener("click", () => openModal(inmueble.id));
    card.addEventListener("keydown", event => {
        if (event.key === "Enter") openModal(inmueble.id);
    });

    return card;
}

async function openModal(id) {
    try {
        currentInmueble = await getInmueble(id);
    } catch (error) {
        showNotice(error.message, "error");
        return;
    }

    const modal = document.getElementById("property-modal");
    const inmueble = currentInmueble;

    modal.querySelector(".property-title").textContent = inmueble.titulo;
    modal.querySelector(".property-zone").textContent = getNombre(zonas, inmueble.zonaId);
    modal.querySelector(".property-type").textContent = getNombre(tipos, inmueble.tipoId);
    modal.querySelector(".property-address").textContent = inmueble.direccion;
    modal.querySelector(".text").textContent = inmueble.descripcion;

    const salePrice = modal.querySelector(".sale-price");
    salePrice.hidden = !inmueble.precioVenta;
    salePrice.textContent = inmueble.precioVenta ? "Venta: " + formatPrecio(inmueble.precioVenta, inmueble.monedaVenta) : "";

    const rentPrice = modal.querySelector(".rent-price");
    rentPrice.hidden = !inmueble.precioAlquiler;
    rentPrice.textContent = inmueble.precioAlquiler ? "Alquiler: " + formatPrecio(inmueble.precioAlquiler, inmueble.monedaAlquiler) : "";

    document.getElementById("map-link").href = buildMapLink(inmueble.direccion);
    document.getElementById("property-whatsapp-button").href = buildWhatsappLink(inmueble.titulo);

    showPhoto(0);
    modal.hidden = false;
    document.body.style.overflow = "hidden";
    document.getElementById("modal-close-button").focus();
}

function closeModal() {
    document.getElementById("property-modal").hidden = true;
    document.body.style.overflow = "";
    currentInmueble = null;
}

function showPhoto(index) {
    const fotos = currentInmueble.fotos || [];
    const gallery = document.getElementById("property-gallery");

    if (fotos.length === 0) {
        gallery.hidden = true;
        return;
    }

    gallery.hidden = false;
    currentPhotoIndex = (index + fotos.length) % fotos.length;

    const image = gallery.querySelector(".gallery-image");
    image.src = fotosRuta + fotos[currentPhotoIndex].archivo;
    image.alt = currentInmueble.titulo;

    document.getElementById("gallery-counter").textContent = (currentPhotoIndex + 1) + " de " + fotos.length;

    const onlyOne = fotos.length < 2;
    document.getElementById("gallery-prev-button").hidden = onlyOne;
    document.getElementById("gallery-next-button").hidden = onlyOne;
}

function nextPhoto() {
    showPhoto(currentPhotoIndex + 1);
}

function prevPhoto() {
    showPhoto(currentPhotoIndex - 1);
}

function buildWhatsappLink(titulo) {
    const mensaje = "Hola, quería consultar por " + titulo;
    return "https://wa.me/" + whatsappNumber + "?text=" + encodeURIComponent(mensaje);
}

function buildMapLink(direccion) {
    return "https://www.google.com/maps/search/?api=1&query=" + encodeURIComponent(direccion);
}

document.addEventListener("DOMContentLoaded", () => {
    const modal = document.getElementById("property-modal");

    initProperties();

    document.getElementById("modal-close-button").addEventListener("click", closeModal);
    document.getElementById("gallery-next-button").addEventListener("click", nextPhoto);
    document.getElementById("gallery-prev-button").addEventListener("click", prevPhoto);

    modal.addEventListener("click", event => {
        if (event.target === modal) closeModal();
    });

    document.addEventListener("keydown", event => {
        if (modal.hidden) return;
        if (event.key === "Escape") closeModal();
        if (event.key === "ArrowRight") nextPhoto();
        if (event.key === "ArrowLeft") prevPhoto();
    });
});