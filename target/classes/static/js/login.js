document.querySelector("form").addEventListener("submit", async (e) => {
    e.preventDefault();
    const correo = e.target.correo.value;
    const password = e.target.password.value;

    const response = await fetch("/login", {
        method: "POST",
        headers: {"Content-Type": "application/x-www-form-urlencoded"},
        body: `correo=${correo}&password=${password}`
    });

    if (response.redirected) {
        window.location.href = response.url;
    } else {
        alert("Credenciales incorrectas");
    }
});
