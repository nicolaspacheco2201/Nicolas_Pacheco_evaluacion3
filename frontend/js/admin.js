document.addEventListener("DOMContentLoaded", () => {
    //Forms
    const form = document.getElementById("crearMuebleForm");
    const formBuscar = document.getElementById("buscarMuebleForm");
    const formActualizar = document.getElementById("actualizarMuebleForm");
    const btnActivar = document.getElementById("btnActivar");
    const btnDesactivar = document.getElementById("btnDesactivar");
    const formEliminar = document.getElementById("eliminarMuebleForm");
    const btnCargarMuebles = document.getElementById("btnCargarMuebles");
    const tablaCuerpo = document.getElementById("tablaMueblesCuerpo");

    //Mensajes
    const mensaje = document.getElementById("mensaje");
    const mensajeBusqueda = document.getElementById("mensajeBusqueda");
    const mensajeUpdate = document.getElementById("mensajeUpdate");
    const mensajeEstado = document.getElementById("mensajeEstado");
    const mensajeEliminar = document.getElementById("mensajeEliminar");
    const mensajeTabla = document.getElementById("mensajeTabla");

    //Crear mueble
    form.addEventListener("submit", async (e) => {
        e.preventDefault();

        //Crea el so de sas (objeto)
        const nuevoMueble = {
            nombre_mueble: document.getElementById("nombre").value,
            tipo: document.getElementById("tipo").value,
            precio_base: parseInt(document.getElementById("precio").value),
            stock: parseInt(document.getElementById("stock").value),
            estado: document.getElementById("estado").value,
            tamano: document.getElementById("tamano").value,
            material: document.getElementById("material").value
        };

        try
        {
            //Ejecuta una accion POST
            const respuesta = await fetch(`${API_URL}/mueble`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(nuevoMueble)
            });

            if (!respuesta.ok)
            {
                mensaje.textContent = "Error al crear el mueble.";
                return;
            }

            mensaje.textContent = "Creación de mueble exitosa.";

            //Limpia el formulario
            form.reset();
        } 
        catch (error)
        {
            console.error(error);
            mensaje.textContent = "Error de conexión con el servidor.";
        }
    });

    //Buscar el mueble a actualizar
    formBuscar.addEventListener("submit", async (e) => {
        e.preventDefault();
        mensajeBusqueda.textContent = "";
        mensajeUpdate.textContent = "";
        formActualizar.style.display = "none";

        const id = document.getElementById("IDbuscar").value;

        if (!id)
        {
            mensajeBusqueda.textContent = "Ingresa un ID";
            return;
        }

        try
        {
            const respuesta = await fetch(`${API_URL}/mueble/` + id);

            if (!respuesta.ok)
            {
                mensajeBusqueda.textContent = "No se encontró el mueble";
                return;
            }

            const mueble = await respuesta.json();

            //Rellenar formulario
            document.getElementById("act_nombre").value = mueble.nombre_mueble;
            document.getElementById("act_tipo").value = mueble.tipo;
            document.getElementById("act_precio").value = mueble.precio_base;
            document.getElementById("act_stock").value = mueble.stock;
            document.getElementById("act_estado").value = mueble.estado;
            document.getElementById("act_tamano").value = mueble.tamano;
            document.getElementById("act_material").value = mueble.material;

            //Mostrar formulario a actualizar
            formActualizar.style.display = "block";
            mensajeBusqueda.textContent = "Mueble encontrado y cargado";
        }
        catch (error)
        {
            console.error(error);
            mensajeBusqueda.textContent = "Error al conectar con el servidor.";
        }
    });

    //Actualizar mueble
    formActualizar.addEventListener("submit", async (e) => {
        e.preventDefault();
        mensajeUpdate.textContent = "";

        const id = document.getElementById("IDbuscar").value;

        if (!id)
        {
            mensajeUpdate.textContent = "ERROR. No hay ID cargado.";
            return;
        }

        //Mueble actualizado
        const muebleActualizado = {
            nombre_mueble: document.getElementById("act_nombre").value,
            tipo: document.getElementById("act_tipo").value,
            precio_base: parseInt(document.getElementById("act_precio").value),
            stock: parseInt(document.getElementById("act_stock").value),
            estado: document.getElementById("act_estado").value,
            tamano: document.getElementById("act_tamano").value,
            material: document.getElementById("act_material").value
        };

        try
        {
            //Ejecuta una accion PUT
            const respuesta = await fetch(`${API_URL}/mueble/` + id, {
                method: "PUT",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(muebleActualizado)
            });

            if (!respuesta.ok)
            {
                mensajeUpdate.textContent = "Error al actualizar el mueble.";
                return;
            }

            mensajeUpdate.textContent = "Mueble actualizado correctamente.";

            //Limpia el formulario
            formBuscar.reset();
            formActualizar.reset();
        }
        catch (error) {
            console.error(error);
            mensajeUpdate.textContent = "Error al conectar con el servidor.";
        }
    });

    //Activar mueble
    btnActivar.addEventListener("click", async () => {
        mensajeEstado.textContent = "";

        const id = document.getElementById("estadoID").value;

        if (!id)
        {
            mensajeEstado.textContent = "Ingresa un ID";
            return;
        }

        try
        {
            //Ejecuta una accion PUT para ACTIVAR
            const respuesta = await fetch(`http://localhost:8080/mueble/${id}/activar`, {
                method: "PUT"
            });

            if (!respuesta.ok)
            {
                mensajeEstado.textContent = "No se pudo activar el mueble.";
                return;
            }

            mensajeEstado.textContent = "Mueble activado.";
        }
        catch (error)
        {
            console.error(error);
            mensajeEstado.textContent = "Error al conectar con el servidor.";
        }
    });

    //Desactivar mueble
    btnDesactivar.addEventListener("click", async () => {
        mensajeEstado.textContent = "";

        const id = document.getElementById("estadoID").value;

        if (!id)
        {
            mensajeEstado.textContent = "Ingresa un ID";
            return;
        }

        try
        {
            //Ejecuta una accion PUT para DESACTIVAR (dejar INACTIVO el mueble)
            const respuesta = await fetch(`http://localhost:8080/mueble/${id}/desactivar`, {
                method: "PUT"
            });

            if (!respuesta.ok)
            {
                mensajeEstado.textContent = "No se pudo desactivar el mueble.";
                return;
            }

            mensajeEstado.textContent = "Mueble desactivado";
        }
        catch (error)
        {
            console.error(error);
            mensajeEstado.textContent = "Error al conectar con el servidor.";
        }
    });

    //Eliminar mueble
    formEliminar.addEventListener("submit", async (e) => {
        e.preventDefault();
        mensajeEliminar.textContent = "";

        const id = document.getElementById("eliminarID").value;

        if (!id)
        {
            mensajeEliminar.textContent = "Ingresa un ID";
            return;
        }

        try
        {
            //Ejecuta una accion DELETE
            const respuesta = await fetch(`http://localhost:8080/mueble/${id}`, {
                method: "DELETE"
            });

            //Distintos mensajes dependiendo de los errores
            if (respuesta.status === 204)
            {
                mensajeEliminar.textContent = "Mueble eliminado.";
            }
            else if (respuesta.status === 404)
            {
                mensajeEliminar.textContent = "No existe un mueble con ese ID.";
            }
            else
            {
                mensajeEliminar.textContent = "Error desconocido al eliminar.";
            }
        }
        catch (error)
        {
            console.error(error);
            mensajeEliminar.textContent = "Error al conectar con el servidor.";
        }
    });

    //Cargar mueble
    btnCargarMuebles.addEventListener("click", async () => {
        mensajeTabla.textContent = "";
        tablaCuerpo.innerHTML = "";

        try
        {
            const respuesta = await fetch(`${API_URL}/mueble`);

            if (!respuesta.ok)
            {
                mensajeTabla.textContent = "No se pudieron cargar los muebles.";
                return;
            }

            const muebles = await respuesta.json();

            if (muebles.length === 0)
            {
                mensajeTabla.textContent = "No hay muebles registrados.";
                return;
            }

            // Insertar cada fila en la tabla
            muebles.forEach(mueble => {
                const fila = document.createElement("tr");

                fila.innerHTML = `
                    <td>${mueble.id_mueble}</td>
                    <td>${mueble.nombre_mueble}</td>
                    <td>${mueble.tipo}</td>
                    <td>${mueble.precio_base}</td>
                    <td>${mueble.stock}</td>
                    <td>${mueble.estado}</td>
                    <td>${mueble.tamano}</td>
                    <td>${mueble.material}</td>
                `;

                tablaCuerpo.appendChild(fila);
            });

            mensajeTabla.textContent = "Tabla de muebles cargada.";
        }
        catch (error)
        {
            console.error(error);
            mensajeTabla.textContent = "Error al conectar con el servidor.";
        }
    });
});