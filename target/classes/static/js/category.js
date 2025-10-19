// static/js/category.js

document.addEventListener('click', function (e) {
  // Guardar categoría
  if (e.target && e.target.id === 'btnGuardar') {
    const nombreEl = document.getElementById('nombre');
    const descripcionEl = document.getElementById('descripcion');
    const nombre = nombreEl ? nombreEl.value.trim() : '';
    const descripcion = descripcionEl ? descripcionEl.value.trim() : '';

    if (!nombre) {
      alert('El nombre es obligatorio');
      return;
    }

    const body = `nombre=${encodeURIComponent(nombre)}&descripcion=${encodeURIComponent(descripcion)}`;
    fetch('/modules/category/guardar', {
      method: 'POST',
      headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
      body
    })
      .then(resp => resp.text())
      .then(html => {
        document.getElementById('main-content').innerHTML = html;
      })
      .catch(err => console.error('Error guardando categoría:', err));
  }

  // Eliminar categoría
  if (e.target && e.target.classList.contains('btn-eliminar-cat')) {
    const id = e.target.getAttribute('data-id');
    if (id && confirm('¿Desea eliminar esta categoría?')) {
      fetch(`/modules/category/eliminar/${id}`)
        .then(resp => resp.text())
        .then(html => {
          document.getElementById('main-content').innerHTML = html;
        })
        .catch(err => console.error('Error eliminando categoría:', err));
    }
  }
});
