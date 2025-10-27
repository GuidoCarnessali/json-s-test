import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;


public class Main {
    public static void main(String[] args) {

        //Creo persona
        Persona p1 = new Persona("Agustin Diaz", 18, "47641915", "Masculino");
        Persona p2 = new Persona("Camila López", 22, "45938210", "Femenino");
        Persona p3 = new Persona("Martín González", 30, "42876123", "Masculino");
        Persona p4 = new Persona("Lucía Fernández", 25, "45129834", "Femenino");
        Persona p5 = new Persona("Joaquín Romero", 27, "43751289", "Masculino");
        Persona p6 = new Persona("Valentina Pérez", 19, "47823456", "Femenino");
        Persona p7 = new Persona("Santiago Torres", 33, "41238975", "Masculino");
        Persona p8 = new Persona("Florencia Cabrera", 21, "46781234", "Femenino");
        Persona p9 = new Persona("Emiliano Castro", 29, "43456781", "Masculino");
        Persona p10 = new Persona("Micaela Ruiz", 24, "45321987", "Femenino");

        //Creo gestora JSON
        GestoraJSON gestoraJSON = new GestoraJSON();

        //Creo gestora de archivo
        OperacionLectoEscritura operacionLectoEscritura = new OperacionLectoEscritura();

        /*
        //Escribo el archivo
        operacionLectoEscritura.writeFile("Personas", gestoraJSON.serializarPersona(p1));

        //Creo mi tokener y leo mi archivo en él
        JSONTokener jsonTokener = new JSONTokener("");
        jsonTokener = operacionLectoEscritura.readFile("Personas");

        //Creo un object y le asigno mi tokener que contiene la info del archivo
        JSONObject jsonObject = new JSONObject(jsonTokener);

        //A mi persona le asigno el object y printeo.
        Persona p2 = gestoraJSON.deserializarPersona(jsonObject);
        System.out.println(p2.toString());
*/

        //momento de pensar el punto 3
        //Momento de probar el punto 3
        Curso curso = new Curso("Promo", 24);
        curso.addPersonas(p1);
        curso.addPersonas(p2);
        curso.addPersonas(p3);
        curso.addPersonas(p4);
        curso.addPersonas(p5);
        curso.addPersonas(p6);
        curso.addPersonas(p7);
        curso.addPersonas(p8);
        curso.addPersonas(p9);
        curso.addPersonas(p10);




        operacionLectoEscritura.writeFile("Cursos", gestoraJSON.serializarCurso(curso));
        JSONTokener jsonTokener = new JSONTokener("");
        jsonTokener = operacionLectoEscritura.readFile("Cursos");

        JSONObject jsonObject = new JSONObject(jsonTokener);
        Curso cursoTest = new Curso();
        cursoTest = gestoraJSON.deserializarCurso(jsonObject);
        System.out.println(cursoTest.toString());


    }
}