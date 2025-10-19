// static/js/modules.js

// Cargar fragmentos dinámicos dentro de #main-content
function loadModule(name) {
  fetch(`/modules/${name}`)
    .then(resp => {
      if (!resp.ok) throw new Error(`HTTP ${resp.status}`);
      return resp.text();
    })
    .then(html => {
      document.getElementById('main-content').innerHTML = html;
      window.scrollTo(0, 0);
    })
    .catch(err => {
      console.error('Error cargando módulo:', err);
      document.getElementById('main-content').innerHTML =
        `<div class="alert alert-danger">No se pudo cargar el módulo ${name}. Comprueba el servidor.</div>`;
    });
}

// Cerrar sesión
function logout() {
  window.location.href = "/logout";
}

// Alternar el menú lateral
function toggleSidebar() {
  const sidebar = document.getElementById("sidebar-wrapper");
  if (sidebar) sidebar.classList.toggle("open");
}
