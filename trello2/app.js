
const input   = document.getElementById("inputTarea");
const estado  = document.getElementById("estado");
const boton   = document.getElementById("btnAgregar");

boton.addEventListener("click", agregarTarea);

function agregarTarea(){

    let texto = input.value.trim();
    let tipo = estado.value;

    if(texto === ""){
        alert("Escribe una tarea");
        return;
    }

    // Crear tarjeta
    let tarjeta = document.createElement("div");
    tarjeta.textContent = texto;
    tarjeta.classList.add("tarea", tipo);

    // Agregar a la columna correcta
    document.getElementById(tipo).appendChild(tarjeta);

    // Limpiar input
    input.value = "";
}

