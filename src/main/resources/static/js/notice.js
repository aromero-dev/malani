let noticeTimer = null;

function showNotice(message, type) {
    const notice = document.getElementById("notice");
    const noticeMessage = document.getElementById("notice-message");

    clearTimeout(noticeTimer);
    noticeMessage.textContent = message;
    notice.classList.remove("is-error", "is-success");
    notice.classList.add(type === "error" ? "is-error" : "is-success");
    notice.hidden = false;

    if (type !== "error") {
        noticeTimer = setTimeout(hideNotice, 4000);
    }
}

function hideNotice() {
    clearTimeout(noticeTimer);
    document.getElementById("notice").hidden = true;
}

document.addEventListener("DOMContentLoaded", () => {
    document.getElementById("notice-close-button").addEventListener("click", hideNotice);
});