enum DiaEnum { LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO, DOMINGO }
interface Identificable {
    String id2();
}

record Producto(String id2, String nombre, double precio) implements Identificable {}

sealed interface Figura permits Circulo, Rectangulo, CuaRectangulo{}

record Circulo(double radio) implements Figura {}
record Rectangulo(double ancho, double alto) implements Figura {}

record CuaRectangulo(double ancho, double alto) implements Figura {}

interface A { default String saludo() { return "A"; } }
interface B { default String saludo() { return "B"; } }

class C implements A, B {
    @Override
    public String saludo() {
        return A.super.saludo() + " y " + B.super.saludo();
    }
}
void main() throws InterruptedException {

    var vt = Thread.startVirtualThread(()->{
        IO.println("Hola desde virtual thread");
    });
   
    vt.join();
    System.out.println("Main continúa");


}

public void MetodosCadena(){

    //valida si contie
    var textoBlank = " MiNombre".isBlank();

    var texto = """
            linea1
            linea2
            linea3
            """;

    texto.lines().forEach(IO::println);

    var caracteres = "aeiou";
    caracteres.chars().forEach(c -> System.out.println((char) c));

    var diaSemana = DiaEnum.LUNES;

    Object obj = 21;

    String resultado = switch (obj) {
        case Integer i -> "Es un entero: " + i;
        case String s -> "Es un string: " + s;
        case null -> "Es null";
        default -> "Otro tipo";
    };

    for (var s : List.of("a", "b", "c")) {

    }

    var p = new Producto("P001", "Laptop", 999.99);

    IO.println(p.id2());



}


