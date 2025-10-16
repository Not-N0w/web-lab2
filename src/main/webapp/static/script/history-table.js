var isFixedR = false;
var hitsTable = document.getElementById("hits-table");
var radiusCheckbox = document.getElementById("radius-checkbox");
var clearButton = document.getElementById("clear-button");

function formatCell(content, maxLength = 7, maxVisible = 5 , minEnd = 2) {
    let display = content;
    if (content.length > maxLength) {
        display = `${content.slice(0, maxVisible)}...${content.slice(-minEnd)}`;
    }

    const span = document.createElement('span');
    span.textContent = display;
    span.title = content;
    return span;
}

function clearTable() {
    const rows = hitsTable.rows;
    for (let i = rows.length - 1; i > 0; i--) {
        hitsTable.deleteRow(i);
    }
}

function updateHitsTable(diff) {
    clearTable();
    diff.forEach(hit => {
        if(isFixedR && hit.r != globalR) return;
        const row = hitsTable.insertRow(1);

        row.insertCell(0).appendChild(formatCell(hit.x.toString()));
        row.insertCell(1).appendChild(formatCell(hit.y.toString()));
        row.insertCell(2).appendChild(formatCell(hit.r.toString()));

        const hitCell = row.insertCell(3);
        hitCell.textContent = hit.isHit ? "Yes" : "No";
        hitCell.title = hit.isHit ? "Hit" : "Miss";

        const execCell = row.insertCell(4);
        execCell.textContent = hit.executionTime;
        execCell.title = hit.executionTime.toString();

        const timeCell = row.insertCell(5);
        timeCell.textContent = hit.currentTime;
        timeCell.title = hit.currentTime;
    });
}


radiusCheckbox.addEventListener(
    "change",
    (event) => {
        isFixedR = !isFixedR;
        updateHitsTable(hits);
    }
);

clearButton.addEventListener("click", async (event) => {
    const response = await fetch(`/web-lab2-1.0-SNAPSHOT/controller`, {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded;charset=UTF-8"
        },
        body: new URLSearchParams({ clearHistory: "true" }).toString()
    });
    if (!response.ok) {
        dropDialog("error", response.status)
        return;
    }

    hits = [];
    clearTable();
    fillCanvas();
});
