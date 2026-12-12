
package c06.p03;

class Persona {
    private String nombre;
    private int edad;

    public Persona() {
        nombre = "(Sin nombre)";
        edad = 0;
    }

    public void imprimirCampos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String valor) {
        nombre = valor;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int valor) {
        edad = valor;
    }
}
