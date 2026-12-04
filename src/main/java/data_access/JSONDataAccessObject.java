package data_access;

import entity.Deck;
import entity.DeckFactory;
import entity.Flashcard;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * DAO for deck data implemented using JSON files to persist the data.
 */
public class JSONDataAccessObject {

    private final DeckFactory deckFactory;

    public JSONDataAccessObject(DeckFactory deckFactory) {
        this.deckFactory = deckFactory;
    }

    public JSONObject convertJSON(Deck deck) {
        List<Flashcard> flashcards = deck.getFlashcards();

        JSONArray flashcardArray = new JSONArray();
        for (int i = 0; i < deck.getFlashcardCount(); i++) {
            JSONObject flashcardObject = new JSONObject();

            flashcardObject.put("question", flashcards.get(i).getQuestion());
            flashcardObject.put("answer", flashcards.get(i).getAnswer());

            flashcardArray.put(flashcardObject);
        }

        JSONObject deckObject = new JSONObject();

        deckObject.put("name", deck.getName());
        deckObject.put("flashcards", flashcardArray);

        return deckObject;
    }

    public Deck parseJSON(JSONObject deckObject) {
        try {
            String name = deckObject.getString("name");

            Deck deck = deckFactory.create(name);

            JSONArray flashcardArray = deckObject.getJSONArray("flashcards");
            for (int i = 0; i < flashcardArray.length(); i++) {
                JSONObject flashcardObject = flashcardArray.getJSONObject(i);

                String question = flashcardObject.getString("question");
                String answer = flashcardObject.getString("answer");

                deck.addFlashcard(new Flashcard(question, answer));
            }

            return deck;
        }
        catch (JSONException ex) {
            return null;
        }
    }

    public boolean save(Deck deck, String filename, Path directory) {
        JSONObject deckObject = convertJSON(deck);
        try {
            Files.writeString(directory.resolve(filename), deckObject.toString());
            return true;
        }
        catch (IOException ex) {
            return false;
        }
    }

    public Deck get(Path path) {
        try {
            JSONObject deckObject = new JSONObject(Files.readString(path));
            return parseJSON(deckObject);
        }
        catch (IOException ex) {
            return null;
        }
    }

    public void deleteDeck(String name, Path directory) {
        try {
            Files.deleteIfExists(directory.resolve(name + ".json"));
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
