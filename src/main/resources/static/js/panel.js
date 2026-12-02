let inmuebles = [];

function initPanel() {
    document.getElementById("logout-button").addEventListener("click", onLogoutClick);
    document.getElementById("add-property-button").addEventListener("click", onNewClick);
    refreshList();
}

async function refreshList() {
    const loading = document.getElementById("loading-message");
    loading.hidden = false;

    try {
        inmuebles = await listInmuebles();
        renderList(inmuebles);
    } catch (error) {
        showNotice(error.message, "error");
    } finally {
        loading.hidden = true;
    }
}

function renderList(lista) {
    const list = document.getElementById("property-list");
    const empty = document.getElementById("property-empty");

    list.innerHTML = "";
    empty.hidden = lista.length > 0;

    lista.forEach(inmueble => list.appendChild(buildItem(inmueble)));
}

function buildItem(inmueble) {
    const item = document.createElement("li");
    item.className = "property-item";

    const title = document.createElement("span");
    title.className = "property-title";
    title.textContent = inmueble.titulo;

    const editButton = document.createElement("button");
    editButton.type = "button";
    editButton.className = "button edit-button";
    editButton.textContent = "Editar";
    editButton.addEventListener("click", () => onEditClick(inmueble.id));

    const deleteButton = document.createElement("button");
    deleteButton.type = "button";
    deleteButton.className = "button delete-button";
    deleteButton.textContent = "Borrar";
    deleteButton.addEventListener("click", () => onDeleteClick(inmueble.id));

    item.append(title, editButton, deleteButton);
    return item;
}

function showListView() {
    document.getElementById("form-view").hidden = true;
    document.getElementById("list-view").hidden = false;
    window.scrollTo(0, 0);
}

function showFormView() {
    document.getElementById("list-view").hidden = true;
    document.getElementById("form-view").hidden = false;
    window.scrollTo(0, 0);
}

function onNewClick() {
    openForm(null);
}

async function onEditClick(id) {
    try {
        const inmueble = await getInmueble(id);
        openForm(inmueble);
    } catch (error) {
        showNotice(error.message, "error");
    }
}

function onDeleteClick(id) {
    askConfirm("¿Querés borrar este inmueble?", async () => {
        try {
            await deleteInmueble(id);
            showNotice("Inmueble borrado", "success");
            refreshList();
        } catch (error) {
            showNotice(error.message, "error");
        }
    });
}

function onLogoutClick() {
    logout();
}

document.addEventListener("DOMContentLoaded", initPanel);