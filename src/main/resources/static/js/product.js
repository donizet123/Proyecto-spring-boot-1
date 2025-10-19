// Guardar producto
document.addEventListener("submit", function(e) {
  if (e.target && e.target.id === "form-producto") {
    e.preventDefault();
    const formData = new FormData(e.target);
    fetch("/modules/product/guardar", {
      method: "POST",
      body: formData
    })
      .then(resp => resp.text())
      .then(html => {
        document.getElementById("main-content").innerHTML = html;
      })
      .catch(err => console.error("Error guardando producto:", err));
  }
});

// Eliminar producto
document.addEventListener("click", function(e) {
  if (e.target && e.target.classList.contains("btn-eliminar-producto")) {
    const id = e.target.getAttribute("data-id");
    if (confirm("¿Desea eliminar este producto?")) {
      fetch(`/modules/product/eliminar/${id}`)
        .then(resp => resp.text())
        .then(html => {
          document.getElementById("main-content").innerHTML = html;
        })
        .catch(err => console.error("Error eliminando producto:", err));
    }
  }
});
