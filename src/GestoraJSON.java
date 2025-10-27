import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class GestoraJSON {


    public JSONObject serializarPersona(Persona p)
    {
        JSONObject jsonObject = null;

        try {

            jsonObject = new JSONObject();
            jsonObject.put("Nombre", p.getNombre());
            jsonObject.put("Edad", p.getEdad());
            jsonObject.put("Dni", p.getDni());
            jsonObject.put("Sexo", p.getSexo());

        }catch (JSONException e)
        {
            e.printStackTrace();
        }

        return jsonObject;

    }

    public Persona deserializarPersona (JSONObject jsonObject)
    {
        Persona p = new Persona();

        try{

            p.setNombre(jsonObject.getString("Nombre"));
            p.setEdad(jsonObject.getInt("Edad"));
            p.setDni(jsonObject.getString("Dni"));
            p.setSexo(String.valueOf(jsonObject.getString("Sexo").charAt(0)));

        }catch (JSONException e)
        {
           e.printStackTrace();
        }

        return p;
    }

    public JSONArray serializarLista (List<Persona> personas)
    {
        JSONArray jsonArray = null;

        try{

            jsonArray = new JSONArray();

            for (Persona x: personas){

                jsonArray.put(serializarPersona(x));
            }

        }catch (JSONException e) {

            e.printStackTrace();
        }

        return jsonArray;
    }

    public List<Persona> deserializarLista(JSONArray jsonArray)
    {
        List<Persona> personas = new ArrayList<>();

        try{

            for(int i=0; i<jsonArray.length(); i++)
            {
                Persona p = deserializarPersona(jsonArray.getJSONObject(i));
                personas.add(p);
            }


        }catch (JSONException e) {

            e.printStackTrace();
        }

        return personas;
    }

    public JSONObject serializarCurso (Curso curso)
    {
        JSONObject jsonObject = null;

        try
        {
            jsonObject = new JSONObject();
            jsonObject.put("nombreCurso", curso.getNombreCurso());
            jsonObject.put("codigoCurso", curso.getCodigoCurso());
            jsonObject.put("personas", serializarLista(curso.getPersonas()));


        }catch (JSONException e){
            e.printStackTrace();
        }

        return jsonObject;
    }

    public Curso deserializarCurso (JSONObject jsonObject)
    {
        Curso curso = new Curso();

        try{

            curso.setNombreCurso(jsonObject.getString("nombreCurso"));
            curso.setCodigoCurso(jsonObject.getInt("codigoCurso"));
            JSONArray jsonArray = jsonObject.getJSONArray("personas");
            List<Persona> personas = deserializarLista(jsonArray);
            for(Persona p: personas)
            {
                curso.addPersonas(p);
            }

        }catch (JSONException e) {

            e.printStackTrace();
        }

        return curso;

    }

    public JSONObject serializarLibro (Libro l)
    {
        JSONObject jsonObject = null;

        try{

            jsonObject = new JSONObject();

            jsonObject.put(l.getTitulo(), "titulo");
            jsonObject.put(l.getAutor(), "autor");

        }catch (JSONException e){

            e.printStackTrace();
        }

        return jsonObject;
    }

    public Libro deserializarLibro (JSONObject jsonObject)
    {
        Libro l = new Libro();

        try{

            l.setTitulo(jsonObject.getString("titulo"));
            l.setAutor(jsonObject.getString("autor"));

        }catch (JSONException e){

            e.printStackTrace();
        }


        return l;
    }

    public JSONArray serializarListaLibros (List<Libro> listaLibros)
    {
        JSONArray jsonArray = null;

        try{

           jsonArray = new JSONArray();

           for(Libro l: listaLibros)
           {
               jsonArray.put(serializarLibro(l));
           }

        }catch (JSONException e){

            e.printStackTrace();
        }

        return jsonArray;
    }

    public List<Libro> deserializarListaLibros (JSONArray jsonArray)
    {
        List<Libro> listaLibros = new ArrayList<>();

        try{

            for (int i=0; i<jsonArray.length(); i++)
            {
                Libro l = deserializarLibro(jsonArray.getJSONObject(i));
                listaLibros.add(l);

            }

        }catch (JSONException e){
            e.printStackTrace();

        }

        return listaLibros;
    }

    public JSONObject serializarBiblioteca (Biblioteca b)
    {
        JSONObject jsonObject = null;

        try{

            jsonObject = new JSONObject();
            jsonObject.put("nombreBiblioteca", b.getNombreBiblioteca());
            jsonObject.put("libros", b.getLibros());

        }catch (JSONException e){
            e.printStackTrace();
        }

        return jsonObject;

    }

    public Biblioteca deserializarBiblioteca (JSONObject jsonObject)
    {
        Biblioteca biblioteca = new Biblioteca();

        try{

            biblioteca.setNombreBiblioteca(jsonObject.getString("nombreBiblioteca"));
            JSONArray jsonArray = new JSONArray();
            List<Libro> libros = deserializarListaLibros(jsonArray);
            for (Libro l: libros)
            {
                biblioteca.addLibro(l);
            }


        }catch (JSONException e){

            e.printStackTrace();
        }


        return biblioteca;
    }



}
