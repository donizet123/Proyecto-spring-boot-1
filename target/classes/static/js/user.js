// static/js/user.js

document.addEventListener('submit', function (e) {
  if (e.target && e.target.id === 'form-usuario') {
    e.preventDefault();
    const formData = new FormData(e.target);
    fetch("/modules/user/guardar", { method: "POST", body: formData })
      .then(resp => resp.text())
      .then(html => {
        document.getElementById('main-content').innerHTML = html;
      })
      .catch(err => console.error('Error guardando usuario:', err));
  }
});

document.addEventListener('click', function (e) {
  if (e.target && e.target.classList.contains('btn-eliminar')) {
    const id = e.target.getAttribute('data-id');
    if (id && confirm('¿Desea eliminar este usuario?')) {
      fetch(`/modules/user/eliminar/${id}`)
        .then(resp => resp.text())
        .then(html => { document.getElementById('main-content').innerHTML = html; })
        .catch(err => console.error('Error eliminando usuario:', err));
    }
  }
});
