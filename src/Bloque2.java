import java.util.List;
import java.util.Map;

public class Bloque2 implements  Prueba {


    @Override
    public void test() {
        var nombre= "Damian";
        var edad = 33;
        var listArray = List.of("Java","Angulare","python");
        var mapProblacion = Map.of("Mexico", 100, "España", 20, "Argentina", 3);


        IO.println( mapProblacion.get("Mexico"));


    }
}
