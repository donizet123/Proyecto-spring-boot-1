// sale.js — funciona con tu modules.js actual

document.addEventListener('click', function (e) {
  if (e.target && e.target.id === 'btnBuscarProducto') buscarProducto();
  if (e.target && e.target.id === 'btnGuardarVenta') guardarVenta();
  if (e.target && e.target.id === 'btnCancelarVenta') cancelarVenta();
  if (e.target && e.target.classList.contains('add-product')) agregarProducto(e);
  if (e.target && e.target.classList.contains('remove-item')) eliminarProducto(e);
});

let productosSeleccionados = [];

function buscarProducto() {
  const query = document.getElementById('buscarProducto').value.trim();
  if (!query) return;

  fetch(`/modules/sale/buscar?q=${encodeURIComponent(query)}`)
    .then(res => res.json())
    .then(data => {
      const tbody = document.getElementById('resultadoBusqueda');
      tbody.innerHTML = '';
      data.forEach(p => {
        const row = `<tr>
          <td>${p.nombre}</td>
          <td>S/ ${p.precio.toFixed(2)}</td>
          <td>${p.stock}</td>
          <td><button class="btn btn-success btn-sm add-product" data-id="${p.id}" data-nombre="${p.nombre}" data-precio="${p.precio}">Agregar</button></td>
        </tr>`;
        tbody.insertAdjacentHTML('beforeend', row);
      });
    })
    .catch(err => console.error('Error al buscar producto:', err));
}

function agregarProducto(e) {
  const btn = e.target;
  const id = btn.dataset.id;
  const nombre = btn.dataset.nombre;
  const precio = parseFloat(btn.dataset.precio);

  const existente = productosSeleccionados.find(p => p.id === id);
  if (existente) {
    existente.cantidad++;
  } else {
    productosSeleccionados.push({ id, nombre, precio, cantidad: 1 });
  }
  renderDetalle();
}

function renderDetalle() {
  const tbody = document.getElementById('detalleVenta');
  tbody.innerHTML = '';
  let total = 0;
  productosSeleccionados.forEach((p, i) => {
    const subtotal = p.precio * p.cantidad;
    total += subtotal;
    const row = `<tr>
      <td>${p.nombre}</td>
      <td>S/ ${p.precio.toFixed(2)}</td>
      <td><input type="number" min="1" value="${p.cantidad}" data-index="${i}" class="form-control form-control-sm cantidad-input"></td>
      <td>S/ ${subtotal.toFixed(2)}</td>
      <td><button class="btn btn-danger btn-sm remove-item" data-index="${i}">X</button></td>
    </tr>`;
    tbody.insertAdjacentHTML('beforeend', row);
  });

  document.getElementById('totalVenta').textContent = total.toFixed(2);

  document.querySelectorAll('.cantidad-input').forEach(input => {
    input.addEventListener('input', function () {
      const idx = this.dataset.index;
      productosSeleccionados[idx].cantidad = parseInt(this.value) || 1;
      renderDetalle();
    });
  });
}

function eliminarProducto(e) {
  const idx = e.target.dataset.index;
  productosSeleccionados.splice(idx, 1);
  renderDetalle();
}

function guardarVenta() {
  if (productosSeleccionados.length === 0) {
    alert('Agrega productos a la venta.');
    return;
  }

  const payload = { productos: productosSeleccionados.map(p => ({ productoId: p.id, cantidad: p.cantidad })) };

  fetch('/modules/sale/guardar', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(payload)
  })
    .then(res => res.json())
    .then(resp => {
      if (resp.success) {
        alert('Venta registrada correctamente.');
        loadModule('sale'); // recarga el módulo
      } else {
        alert('Error al guardar la venta.');
      }
    })
    .catch(err => console.error('Error al guardar venta:', err));
}

function cancelarVenta() {
  if (confirm('¿Cancelar la venta actual?')) {
    productosSeleccionados = [];
    renderDetalle();
  }
}
