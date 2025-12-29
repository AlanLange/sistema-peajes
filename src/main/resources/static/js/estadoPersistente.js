/**
 * Módulo para manejar la persistencia de estado en vistas
 * Cumple con el requerimiento de mantener el estado al recargar la página
 */

const EstadoPersistente = {
    /**
     * Guarda el estado actual de la vista en sessionStorage
     * @param {string} vistaId - Identificador único de la vista
     * @param {object} estado - Objeto con el estado a guardar
     */
    guardar: function(vistaId, estado) {
        try {
            sessionStorage.setItem(`estado_${vistaId}`, JSON.stringify(estado));
        } catch (e) {
            console.error("Error al guardar estado:", e);
        }
    },

    /**
     * Recupera el estado guardado de la vista
     * @param {string} vistaId - Identificador único de la vista
     * @returns {object|null} - Estado recuperado o null si no existe
     */
    recuperar: function(vistaId) {
        try {
            const estadoStr = sessionStorage.getItem(`estado_${vistaId}`);
            return estadoStr ? JSON.parse(estadoStr) : null;
        } catch (e) {
            console.error("Error al recuperar estado:", e);
            return null;
        }
    },

    /**
     * Limpia el estado guardado de la vista
     * @param {string} vistaId - Identificador único de la vista
     */
    limpiar: function(vistaId) {
        try {
            sessionStorage.removeItem(`estado_${vistaId}`);
        } catch (e) {
            console.error("Error al limpiar estado:", e);
        }
    },

    /**
     * Guarda un campo específico del estado
     * @param {string} vistaId - Identificador único de la vista
     * @param {string} campo - Nombre del campo
     * @param {any} valor - Valor a guardar
     */
    guardarCampo: function(vistaId, campo, valor) {
        const estado = this.recuperar(vistaId) || {};
        estado[campo] = valor;
        this.guardar(vistaId, estado);
    },

    /**
     * Recupera un campo específico del estado
     * @param {string} vistaId - Identificador único de la vista
     * @param {string} campo - Nombre del campo
     * @returns {any} - Valor del campo o undefined
     */
    recuperarCampo: function(vistaId, campo) {
        const estado = this.recuperar(vistaId);
        return estado ? estado[campo] : undefined;
    },

    /**
     * Restaura los valores de un formulario desde el estado guardado
     * @param {string} vistaId - Identificador único de la vista
     * @param {object} camposPorDefecto - Campos con valores por defecto
     */
    restaurarFormulario: function(vistaId, camposPorDefecto = {}) {
        const estado = this.recuperar(vistaId) || {};
        
        Object.keys(camposPorDefecto).forEach(campo => {
            const elemento = document.getElementById(campo);
            if (elemento) {
                const valor = estado[campo] !== undefined ? estado[campo] : camposPorDefecto[campo];
                if (elemento.tagName === 'SELECT') {
                    elemento.value = valor;
                } else if (elemento.type === 'checkbox') {
                    elemento.checked = valor;
                } else {
                    elemento.value = valor;
                }
            }
        });
    },

    /**
     * Restaura datos mostrados (no inputs) desde el estado guardado
     * @param {string} vistaId - Identificador único de la vista
     * @param {object} elementosPorDefecto - IDs de elementos y valores por defecto
     */
    restaurarDatos: function(vistaId, elementosPorDefecto = {}) {
        const estado = this.recuperar(vistaId) || {};
        
        Object.keys(elementosPorDefecto).forEach(elementoId => {
            const elemento = document.getElementById(elementoId);
            if (elemento) {
                const valor = estado[elementoId] !== undefined ? estado[elementoId] : elementosPorDefecto[elementoId];
                elemento.textContent = valor;
            }
        });
    },

    /**
     * Guarda automáticamente el estado de inputs cuando cambian
     * @param {string} vistaId - Identificador único de la vista
     * @param {string[]} camposIds - IDs de los campos a monitorear
     */
    autoGuardar: function(vistaId, camposIds) {
        camposIds.forEach(campoId => {
            const elemento = document.getElementById(campoId);
            if (elemento) {
                elemento.addEventListener('change', () => {
                    const valor = elemento.type === 'checkbox' ? elemento.checked : elemento.value;
                    this.guardarCampo(vistaId, campoId, valor);
                });
            }
        });
    }
};
