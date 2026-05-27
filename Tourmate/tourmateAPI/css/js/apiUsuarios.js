const API_URL = "http://localhost:8081/api/usuarios";

document.addEventListener("DOMContentLoaded", () => {
    cargarUsuarios();

    const form = document.getElementById("formUsuario");
    form.addEventListener("submit", guardarUsuario);
});

let usuarioEditando = null;

// Cargar usuarios
function cargarUsuarios() {
    fetch(API_URL)
        .then(res => res.json())
        .then(usuarios => {
            const tbody = document.getElementById("tablaUsuarios");
            tbody.innerHTML = "";

            usuarios.forEach(u => {
                const fila = `
                    <tr class="${u.rol.toLowerCase()}">
                        <td>${u.id_usuario}</td>
                        <td>${u.nombre}</td>
                        <td>${u.correo}</td>
                        <td>${u.edad}</td>
                        <td>${u.telefono}</td>
                        <td>${u.pais_origen}</td>
                        <td>${u.idioma_preferido}</td>
                        <td>${u.rol}</td>
                        <td>
                            <button onclick="editarUsuario(${u.id_usuario})">Editar</button>
                            <button onclick="eliminarUsuario(${u.id_usuario})">Eliminar</button>
                        </td>
                    </tr>
                `;
                tbody.innerHTML += fila;
            });
        })
        .catch(err => console.error("Error cargando usuarios:", err));
}

// --------------------------------------------------
// Guardar o actualizar usuario
// --------------------------------------------------
function guardarUsuario(e) {
    e.preventDefault();

    const usuario = {
        nombre: document.getElementById("nombre").value,
        correo: document.getElementById("correo").value,
        edad: document.getElementById("edad").value,
        telefono: document.getElementById("telefono").value,
        pais_origen: document.getElementById("pais_origen").value,
        idioma_preferido: document.getElementById("idioma_preferido").value,
        rol: document.getElementById("rol").value,
        
        // valores que tu API requiere
        password: "12345",
        fecha_creacion: new Date().toISOString(),
        tipo_experiencia: ""
    };

    const method = usuarioEditando ? "PUT" : "POST";
    const url = usuarioEditando ? `${API_URL}/${usuarioEditando}` : API_URL;

    fetch(url, {
        method: method,
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(usuario)
    })
    .then(res => res.json())
    .then(() => {
        alert(usuarioEditando ? "Usuario actualizado" : "Usuario creado");
        usuarioEditando = null;
        document.getElementById("formUsuario").reset();
        cargarUsuarios();
    })
    .catch(err => console.error("Error guardando:", err));
}

// --------------------------------------------------
// Editar usuario
// --------------------------------------------------
function editarUsuario(id) {
    fetch(`${API_URL}/${id}`)
        .then(res => res.json())
        .then(u => {
            usuarioEditando = id;

            document.getElementById("nombre").value = u.nombre;
            document.getElementById("correo").value = u.correo;
            document.getElementById("edad").value = u.edad;
            document.getElementById("telefono").value = u.telefono;
            document.getElementById("pais_origen").value = u.pais_origen;
            document.getElementById("idioma_preferido").value = u.idioma_preferido;
            document.getElementById("rol").value = u.rol;
        });
}

// --------------------------------------------------
// Eliminar usuario
// --------------------------------------------------
function eliminarUsuario(id) {
    if (!confirm("¿Seguro que deseas eliminar este usuario?")) return;

    fetch(`${API_URL}/${id}`, { method: "DELETE" })
        .then(() => {
            alert("Usuario eliminado");
            cargarUsuarios();
        })
        .catch(err => console.error("Error eliminando:", err));
}
