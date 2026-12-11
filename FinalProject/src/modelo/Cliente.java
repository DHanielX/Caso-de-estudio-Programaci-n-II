// ARQUITECTURA PERMITE MODELAR AL OBJETO
// ENCAPSULAMIENTO 2 ATRIBUTOS PRIVATE
package modelo;

public class Cliente {

    private String nombre;

    private String cedula;

//CONSTRUCTOR MISMA CLASE
    public Cliente(String nombre, String cedula) {

        this.nombre = nombre;

        this.cedula = cedula;

    }

// METODOS GET  --> OBSERVAR CONSUMIR CELDA
    public String getnombre() {

        return nombre;

    }

    public String getcedula() {

        return cedula;

    }

}
