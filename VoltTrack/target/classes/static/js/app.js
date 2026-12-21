// JavaScript opcional: hace la aplicación más interactiva, pero el cálculo real
// se vuelve a hacer en Java en el servidor (no se confía en el navegador).
document.addEventListener('DOMContentLoaded', () => {
    const tipo = document.querySelectorAll('input[name="tipo"]');
    const energia = document.getElementById('energia');
    const precio = document.getElementById('precio');
    const conexion = document.getElementById('conexion');
    const campoConexion = document.getElementById('campo-conexion');
    const coste = document.getElementById('coste-preview');

    function numero(valor) {
        const resultado = Number.parseFloat(String(valor).trim().replace(',', '.'));
        return Number.isFinite(resultado) && resultado >= 0 ? resultado : 0;
    }

    function actualizarVistaPrevia() {
        const publica = document.querySelector('input[name="tipo"]:checked')?.value === 'publica';
        campoConexion.classList.toggle('oculto', !publica);
        const total = numero(energia.value) * numero(precio.value) + (publica ? numero(conexion.value) : 0);
        coste.textContent = new Intl.NumberFormat('es-ES', {
            style: 'currency', currency: 'EUR'
        }).format(total);
    }

    tipo.forEach(opcion => opcion.addEventListener('change', actualizarVistaPrevia));
    [energia, precio, conexion].forEach(campo => campo.addEventListener('input', actualizarVistaPrevia));
    actualizarVistaPrevia();
});
