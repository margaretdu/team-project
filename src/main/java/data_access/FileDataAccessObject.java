package data_access;

import entity.Deck;
import entity.Flashcard;
import org.json.JSONException;
import use_case.import_deck.ImportDeckDataAccessInterface;
import use_case.save_deck.SaveDeckDataAccessInterface;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.List;

import org.json.JSONObject;
import org.json.JSONArray;

/**
 * DAO for deck data implemented using Files to persist the data.
 */
public class FileDataAccessObject implements SaveDeckDataAccessInterface,
                                             ImportDeckDataAccessInterface {

    private final DeckDataAccessObject deckDataAccessObject;
    static final Path DIRECTORY = Path.of("saved_decks");

    public FileDataAccessObject(DeckDataAccessObject deckDataAccessObject) {
        this.deckDataAccessObject = deckDataAccessObject;
    }

    private static JSONObject convertJSON(Deck deck) {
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

    private static Deck parseJSON(JSONObject deckObject) {
        String name = deckObject.getString("name");

        Deck deck = deckDataAccessObject.getDeckFactory().create(name);

        JSONArray flashcardArray = deckObject.getJSONArray("flashcards");
        for (int i = 0; i < flashcardArray.length(); i++) {
            JSONObject flashcardObject = flashcardArray.getJSONObject(i);

            String question = flashcardObject.getString("question");
            String answer = flashcardObject.getString("answer");

            deck.addFlashcard(new Flashcard(question, answer));
        }

        return deck;
    }

    /**
     * Saves the deck.
     * @param deck the deck to save
     * @param filename the name of the file the deck will be saved in
     */
    public static void save(Deck deck, String filename) {
        JSONObject deckObject = convertJSON(deck);
        try {
            Files.writeString(DIRECTORY.resolve(filename), deckObject.toString(2));
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public Deck getDeck(String name) {
        return deckDataAccessObject.getDeck(name);
    }

    /**
     * Returns the deck saved in the file with the given filename
     * @param filename the filename of the file that the deck is saved in
     * @return the deck saved in the file with the given filename, or null if such a file does not exist.
     */
    public static Deck get(String filename) {
        try {
            JSONObject deckObject = new JSONObject(Files.readString(DIRECTORY.resolve(filename)));
            return parseJSON(deckObject);
        } catch (IOException ex) {
            return null;
        }
    }

    @Override
    public void addDeck(Deck deck) {
        deckDataAccessObject.save(deck);
    }

    public static void deleteDeck(String name) {
        try {
            Files.deleteIfExists(DIRECTORY.resolve(name + ".json"));
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
