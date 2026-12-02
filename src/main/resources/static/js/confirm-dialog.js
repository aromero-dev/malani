let onYes = null;

function askConfirm(mensaje, callback) {
    document.getElementById("confirm-message").textContent = mensaje;
    onYes = callback;
    document.getElementById("confirm-dialog").hidden = false;
    document.getElementById("confirm-no-button").focus();
}

function closeConfirm() {
    document.getElementById("confirm-dialog").hidden = true;
    onYes = null;
}

function onYesClick() {
    const action = onYes;
    closeConfirm();
    if (action) action();
}

function onNoClick() {
    closeConfirm();
}

document.addEventListener("DOMContentLoaded", () => {
    const dialog = document.getElementById("confirm-dialog");

    document.getElementById("confirm-yes-button").addEventListener("click", onYesClick);
    document.getElementById("confirm-no-button").addEventListener("click", onNoClick);

    dialog.addEventListener("click", event => {
        if (event.target === dialog) onNoClick();
    });

    document.addEventListener("keydown", event => {
        if (!dialog.hidden && event.key === "Escape") onNoClick();
    });
});