
const btn = document.getElementById("btn");

btn.addEventListener("click", agregarTarea);

function agregarTarea(){

    const input = document.getElementById("texto");
    const estado = document.getElementById("estado");
    const lista = document.getElementById("lista");

    const texto = input.value.trim();
    const tipo = estado.value;

    // Validación
    if(texto === ""){
        alert("Escribe una tarea");
        return;
    }

    // Crear tarjeta
    const tarea = document.createElement("div");
    tarea.classList.add("tarea", tipo);
    tarea.textContent = texto;

    // Agregar a la lista
    lista.appendChild(tarea);

    // Limpiar input
    input.value="";
}
