var rButtons = document.querySelectorAll('input[name="r-button"]');
var rSpan = document.getElementById("r-value")

var yInput = document.getElementById("y-input");
var yUpperBound = 3;
var yLowerBound = -3;

var xSelect = document.getElementById("x-select");

var hitForm = document.getElementById("hit-form");

function preValidation(value) {
    return value.replace(/,/g, ".").trim();
}

function numberValidation(lowerBound, upperBound, value) {
    if(!(/^-?(?:\d+|\d*\.\d+)$/.test(value))) {
        dropDialog("warning", "Invalid number! <br>(Changed to 1)");
        return 1
    }
    if(value > upperBound) {
        dropDialog("warning","Value must be lower than " + upperBound + "!<br>(Changed to " + upperBound + ")");
        return upperBound
    }
    if(value < lowerBound) {
        dropDialog("warning","Value must be uppermore than " + lowerBound + "!<br>(Changed to " + lowerBound + ")");
        return lowerBound
    }
    return value;
}


function updateYCoordinate(value) {
    globalY = numberValidation(yLowerBound, yUpperBound, preValidation(value));
    yInput.value = globalY
}

function validateForm() {
    if (globalR == null) {
        return { message: "R must not be null!", isValid: false };
    }
    return { isValid: true };
}
yInput.addEventListener(
    "change",
    (event) => {
    updateYCoordinate(event.target.value);
    fillCanvas()
});

rButtons.forEach((button) => {
    button.addEventListener(
        "click",
        (event) => {
            globalR = Number(event.target.value);
            rSpan.innerHTML = globalR;
            fillCanvas();
            updateHitsTable([...hits].reverse());
        });
});

xSelect.addEventListener(
    "change",
    (event) => {
    globalX = event.target.value;
    fillCanvas()
});

hitForm.addEventListener(
    'submit',
    async function (event) {
        event.preventDefault();
        let {isValid, message} = validateForm();
        if(!isValid) {
            dropDialog("error", message);
            return;
        }
        const url = new URL('/web-lab2-1.0-SNAPSHOT/controller', window.location.origin);
        url.searchParams.append('x', globalX);
        url.searchParams.append('y', globalY);
        url.searchParams.append('r', globalR);

        window.location.href = url.toString();
});
