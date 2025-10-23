import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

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
            p.setSexo(jsonObject.getString("Sexo").charAt(0));

        }catch (JSONException e)
        {
            e.printStackTrace();
        }

        return p;
    }




}
