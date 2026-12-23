// Control de opciones vista editor cv y vista previa cv
document.addEventListener("DOMContentLoaded", () => {

    const buttons = document.querySelectorAll("[data-view]");
    const editorView = document.getElementById("view-editor");
    const previewView = document.getElementById("view-preview");
    const progressStatus = document.getElementById("progress-status");

	// Función que cambia el contenido visible y muestra una vista u otra
    function changeView(view) {

        const showEditor = view === "editor";

        // Mostramos una vista y ocultamos la otra
        editorView.hidden = !showEditor;
        previewView.hidden = showEditor;

        // Actualizamos el estado de los botones del indicador
        document.querySelectorAll(".progress-step").forEach(button => {

            const isActive = button.dataset.view === view;

            button.classList.toggle("active", isActive);
            button.setAttribute("aria-pressed", isActive);

        });

        // Actualizamos el texto del progreso
        progressStatus.textContent = showEditor
            ? "Paso 1 de 2"
            : "Paso 2 de 2";

        // Llevamos el foco al título de la vista seleccionada
        const title = showEditor
            ? document.getElementById("editor-section-title")
            : document.getElementById("preview-title");

        title?.setAttribute("tabindex", "-1");
        title?.focus();

    }

    // Escuchamos los botones que cambian de vista
    buttons.forEach(button => {

        button.addEventListener("click", () => {
            changeView(button.dataset.view);
        });

    });

    // Estado inicial: editor visible
    changeView("editor");

});


//const addExperienceButton = document.getElementById("btn-add-experience");
//const experienceFormContainer = document.getElementById("experience-form-container");
//
//if (addExperienceButton && experienceFormContainer) {
//
//    addExperienceButton.addEventListener("click", () => {
//
//        experienceFormContainer.classList.toggle("is-hidden");
//
//        const isHidden = experienceFormContainer.classList.contains("is-hidden");
//
//        addExperienceButton.textContent = isHidden
//            ? "+ Añadir experiencia"
//            : "Cancelar";
//
//        if (!isHidden) {
//            experienceFormContainer.querySelector("input")?.focus();
//        }
//    });
//}
//
//const addButton = document.getElementById("btn-add-element");
//const elementFormContainer = document.getElementById("element-form-container");
//
//if (addButton && elementFormContainer) {
//
//    addButton.addEventListener("click", () => {
//
//        elementFormContainer.classList.toggle("is-hidden");
//
//        const isHidden = elementFormContainer.classList.contains("is-hidden");
//
//        addButton.textContent = isHidden
//            ? "+ Añadir nueva"
//            : "Cancelar";
//
//        if (!isHidden) {
//            elementFormContainer.querySelector("input")?.focus();
//        }
//    });
//}

// BOTONES PARA MOSTRAR Y OCULTAR FORMULARIOS

const addButtons = document.querySelectorAll(".btn-add-element");

addButtons.forEach(button => {

    const formContainer = button.nextElementSibling;

    if (!formContainer) return;

    button.addEventListener("click", () => {

        formContainer.classList.toggle("is-hidden");

        const isHidden = formContainer.classList.contains("is-hidden");

        button.textContent = isHidden
            ? button.dataset.addText
            : "Cancelar";

        if (!isHidden) {
            formContainer.querySelector("input")?.focus();
        }

    });

});

const toast = document.querySelector("#toast");

if (toast) {
    requestAnimationFrame(() => {
        toast.classList.add("show");
    });

    setTimeout(() => {
        toast.classList.remove("show");

        setTimeout(() => {
            toast.remove();
        }, 300);

    }, 3000);
}