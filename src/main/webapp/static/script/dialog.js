const dialog = document.getElementById("dialog-window");
const dialogButton = document.getElementById("got-it");
var dialogType = document.getElementById("dialog-window-type");
var dialogText = document.getElementById("dialog-window-text");

function dropDialog(type, message) {
    dialog.classList.add(type);
    dialog.classList.remove("hidden");
    dialogType.innerHTML=type.toUpperCase();
    dialogText.innerHTML=message;
}

function hideDialog() {
    if(!dialog.classList.contains("hidden")) {
        dialog.classList.add("hidden");
    }
}
