
record Persona(String nombre, int edad) {
    public Persona {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre inválido");
        }
        if (edad < 0) {
            throw new IllegalArgumentException("Edad inválida");
        }
        // El compilador genera automáticamente:
        // this.nombre = nombre;
        // this.edad = edad;
    }
}
void main() {
    
}
