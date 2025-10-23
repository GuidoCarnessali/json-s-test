import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;


public class Main {
    public static void main(String[] args) {

        //Creo persona
        Persona p1 = new Persona("Agustin Diaz", 18, "47641915", 'M');

        //Creo gestora JSON
        GestoraJSON gestoraJSON = new GestoraJSON();

        //Creo gestora de archivo
        OperacionLectoEscritura operacionLectoEscritura = new OperacionLectoEscritura();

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

    }
}