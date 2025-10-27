import java.util.ArrayList;
import java.util.List;

public class Curso {

    private String nombreCurso;
    private int codigoCurso;
    private List<Persona> personas = new ArrayList<Persona>();

    public Curso(String nombreCurso, int codigoCurso) {
        this.nombreCurso = nombreCurso;
        this.codigoCurso = codigoCurso;
        this.personas = personas;
    }

    public Curso() {
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public int getCodigoCurso() {
        return codigoCurso;
    }

    public void setCodigoCurso(int codigoCurso) {
        this.codigoCurso = codigoCurso;
    }

    public List<Persona> getPersonas() {
        return personas;
    }

    public void addPersonas (Persona p)
    {
        personas.add(p);

    }

    public void mostrarPersonas (){

        for (Persona p: personas)
        {
            System.out.println("\n");
            System.out.println(p.toString());
        }

    }

    @Override
    public String toString() {
        return "Curso: " +
                "nombreCurso: " + nombreCurso + "\n" +
                "codigoCurso: " + codigoCurso + "\n" +
                "personas: " + personas.toString();

    }
}
