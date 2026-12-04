package api;

import okhttp3.ResponseBody;
import org.json.JSONObject;
import org.json.JSONArray;

import java.io.IOException;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * DictionaryDatabase class.
 */
public class DictionaryInteractor {
    // constants
    private static final String API_URL = "https://api.dictionaryapi.dev/api/v2/entries/en/";
    private static final String MEANINGS = "meanings";
    private static final String DEFINITIONS = "definitions";
    private static final String DEFINITION = "definition";
    private static final String EXAMPLE = "example";

    // status codes
    private static final int SUCCESS = 200;
    private static final int NOT_FOUND = 404;

    private final String word;

    // constructor
    public DictionaryInteractor(String word) {
        this.word = word;
    }

    // helper function
    /**
     * Requests the dictionary API for a word. Returns the JSONObject formatted request.
     */
    public JSONObject GetResponse() {
        final OkHttpClient client = new OkHttpClient().newBuilder().build();

        // Making the URL according to the original README
        String url = API_URL + word;

        // Building the request
        Request request = new Request.Builder()
                .url(url)
                .build();

        try (Response response = client.newCall(request).execute();){
            // Getting the response (JSONArray)
            if (response.code() == NOT_FOUND) {
                throw new IllegalAccessException("No dictionary entry found for " + word + ".");
            } else if (response.code() != SUCCESS) {
                throw new IOException("Dictionary service returned HTTP " + response.code() + ".");
            }
            return new JSONArray(response.body().string()).getJSONObject(0);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage(), e);
        }

    }

    /**
     * Gets the definition for a word.
     */
    public String GetDefinition() {

        final JSONObject responseBody = GetResponse();

        return responseBody.getJSONArray(MEANINGS)
                .getJSONObject(0)
                .getJSONArray(DEFINITIONS)
                .getJSONObject(0)
                .getString(DEFINITION);

    }

}
