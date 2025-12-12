document.addEventListener("DOMContentLoaded", () => {
    //Forms
    const btnCargarCatalogo = document.getElementById("btnCargarCatalogo");
    const catalogoCuerpo = document.getElementById("catalogoCuerpo");
    const seleccionVariante = document.getElementById("seleccionVariante");
    const btnAgregarCarrito = document.getElementById("btnAgregarCarrito");
    const btnConfirmarCotizacion = document.getElementById("btnConfirmarCotizacion");

    //Mensajes
    const mensajeCatalogo = document.getElementById("mensajeCatalogo");
    const mensajeCarrito = document.getElementById("mensajeCarrito");
    const mensajeConfirmacion = document.getElementById("mensajeConfirmacion");

    //Lista
    let carrito = [];

    //Cargar catalogo
    btnCargarCatalogo.addEventListener("click", async() => {
        mensajeCatalogo.textContent = "";
        catalogoCuerpo.innerHTML = "";

        try
        {
            const respuesta = await fetch(`${API_URL}/mueble`);

            if (!respuesta.ok)
            {
                mensajeCatalogo.textContent = "No se pudieron cargar los muebles.";
                return;
            }

            const muebles = await respuesta.json();

            if (muebles.length === 0)
            {
                mensajeCatalogo.textContent = "No hay muebles registrados.";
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

                catalogoCuerpo.appendChild(fila);
            });

            mensajeCatalogo.textContent = "Tabla de muebles cargada.";
        }
        catch (error)
        {
            console.error(error);
            mensajeCatalogo.textContent = "Error al conectar con el servidor.";
        }
    });

    //Cargar variantes para cotizacion
    variantesDisponibles.forEach(v => {
        const option = document.createElement("option");
        option.value = v.nombre;
        option.textContent = `${v.nombre} (+${v.precio_extra})`;
        seleccionVariante.appendChild(option);
    });

    //Agregar al carro
    btnAgregarCarrito.addEventListener("click", async () => {
        mensajeCarrito.textContent = "";

        const id = document.getElementById("inputID").value;
        const varianteSeleccionada = seleccionVariante.value;

        if (!id)
        {
            mensajeCarrito.textContent = "Ingresa un ID.";
            return;
        }

        if (!varianteSeleccionada) //En caso DE
        {
            mensajeCarrito.textContent = "Ingresa una variante.";
            return;
        }

        try
        {
            const respuesta = await fetch(`http://localhost:8080/mueble/${id}`);

            if(!respuesta.ok)
            {
                mensajeCarrito.textContent = "No se encontró el mueble";
                return;
            }

            //Constantes de mueble, variante, cantidad, subtotal
            const mueble = await respuesta.json();
            const variante = variantesDisponibles.find(v => v.nombre === varianteSeleccionada);
            const cantidad = parseInt(document.getElementById("inputCantidad").value);
            const subtotal = (mueble.precio_base + variante.precio_extra) * cantidad;

            //El item para la cotizacion
            const item = {
                mueble: mueble,
                variante: {
                    nombre: variante.nombre,
                    precio_extra: variante.precio_extra
                },
                cantidad: cantidad,

                // Datos para mostrar en tabla
                nombre: mueble.nombre_mueble,
                tipo: mueble.tipo,
                tamano: mueble.tamano,
                costoBase: mueble.precio_base,
                nombreVariante: variante.nombre,
                costoExtra: variante.precio_extra,
                subtotal: subtotal
            }

            //Añade a la lista y actualiza la tabla
            carrito.push(item);
            actualizarTablaCarrito();

            mensajeCarrito.textContent = "Producto añadido correctamente.";
        }
        catch (error)
        {
            console.error(error);
            mensajeCarrito.textContent = "Error al conectar con el servidor.";
        }
    });

    //Confirmar cotizacion
    btnConfirmarCotizacion.addEventListener("click", async () => {
        mensajeConfirmacion.textContent = "";

        if (carrito.length === 0)
        {
            mensajeConfirmacion.textContent = "El carrito está vacío.";
            return;
        }

        //La cotizacion en si
        const cotizacion = {
            items: carrito.map(item => ({
                mueble: item.mueble,
                variante: item.variante,
                cantidad: item.cantidad
            }))
        };

        try
        {
            //Ejecuta una accion POST para cotizacion
            const respuesta = await fetch(`${API_URL}/cotizacion`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(cotizacion)
            });

            if (!respuesta.ok)
            {
                mensajeConfirmacion.textContent = "Error en la cotización.";
                return;
            }

            mensajeConfirmacion.textContent = "Cotización confirmada.";

            //Vacia el carrito y actualiza la tabla
            carrito = [];
            actualizarTablaCarrito();
        }
        catch (error)
        {
            console.error(error);
            mensajeConfirmacion.textContent = "Error al conectar con el servidor.";
        }
    });


    //Actualizar la tabla carrito
    function actualizarTablaCarrito()
    {
        const carritoCuerpo = document.getElementById("carritoCuerpo");
        carritoCuerpo.innerHTML = "";

        let total = 0;

        //Llena la tabla con datos
        carrito.forEach(item => {
            const fila = document.createElement("tr");

            fila.innerHTML = `
                <td>${item.nombre}</td>
                <td>${item.tipo}</td>
                <td>${item.tamano}</td>
                <td>${item.costoBase}</td>
                <td>${item.nombreVariante}</td>
                <td>${item.costoExtra}</td>
                <td>${item.cantidad}</td>
                <td>${item.subtotal}</td>
            `;

            carritoCuerpo.appendChild(fila);

            total += item.subtotal;
        });

        document.getElementById("total").textContent = total;
    }
});