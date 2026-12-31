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

    var vt1 = Thread.ofVirtual().start(() -> {
        System.out.println("Hola desde virtual thread");
    });
    vt1.join();

    var vt = Thread.startVirtualThread(()->{
        IO.println("Hola desde virtual thread " + Thread.currentThread().isVirtual());
    });

    vt.join();
    System.out.println("Main continúa");

    var vt2 = Thread.ofVirtual().unstarted(() -> System.out.println("Hola"));
    vt2.start();

    // Platform thread
    var pt = Thread.ofPlatform().start(() -> {});
    System.out.println(pt.isVirtual());   // false

// Virtual thread
    var vt3 = Thread.ofVirtual().start(() -> {});
    System.out.println(vt3.isVirtual());

    var builder = Thread.ofVirtual()
            .name("mi-virtual-", 0);   // nombre con prefijo y contador

    var vt5 = builder.start(() -> {
        System.out.println(Thread.currentThread().getName());
    });
    vt5.join();
// mi-virtual-


    var threads = new ArrayList<Thread>();
    for (int i = 0; i < 10_000; i++) {
        final int id = i;
        var vt6 = Thread.ofVirtual()
                .name("vt6-" + id)
                .start(() -> {
                    // tarea
                    IO.println(id);
                });
        threads.add(vt6);
    }
    for (var t : threads) t.join();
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


