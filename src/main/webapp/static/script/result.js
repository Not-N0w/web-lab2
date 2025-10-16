const backButton = document.getElementById("back-button")

backButton.addEventListener(
'click',
 function (event) {
       event.preventDefault();
       const url = `/web-lab2-1.0-SNAPSHOT?update=${Date.now()}`;
       window.location.assign(url);
});
