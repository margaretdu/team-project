package data_access;

import entity.Deck;
import entity.Flashcard;
import org.json.JSONException;
import use_case.get_all_saved_decks.GetAllSavedDecksDataAccessInterface;
import use_case.import_deck.ImportDeckDataAccessInterface;
import use_case.save_deck.SaveDeckDataAccessInterface;

import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

import org.json.JSONObject;
import org.json.JSONArray;

/**
 * DAO for deck data implemented using Files to persist the data.
 */
public class FileDataAccessObject implements SaveDeckDataAccessInterface,
                                             ImportDeckDataAccessInterface,
                                             GetAllSavedDecksDataAccessInterface {

    private final DeckDataAccessObject deckDataAccessObject;
    private final Path directory;

    public FileDataAccessObject(DeckDataAccessObject deckDataAccessObject) {
        this.deckDataAccessObject = deckDataAccessObject;
        this.directory = Path.of("saved_decks");
    }

    private JSONObject convertJSON(Deck deck) {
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

    private Deck parseJSON(JSONObject deckObject) {
        try {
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
        catch (JSONException ex) {
            return null;
        }
    }

    @Override
    public boolean save(Deck deck, String filename) {
        JSONObject deckObject = convertJSON(deck);
        try {
            Files.writeString(directory.resolve(filename), deckObject.toString());
            return true;
        }
        catch (IOException ex) {
            return false;
        }
    }

    @Override
    public Deck getDeck(String name) {
        return deckDataAccessObject.getDeck(name);
    }

    private Deck get(Path path) {
        try {
            JSONObject deckObject = new JSONObject(Files.readString(path));
            return parseJSON(deckObject);
        } catch (IOException ex) {
            return null;
        }
    }

    @Override
    public Deck get(String filename) {
        return get(directory.resolve(filename));
    }

    @Override
    public void addDeck(Deck deck) {
        deckDataAccessObject.save(deck);
    }

    @Override
    public List<String> getSavedDecks() {
        ArrayList<String> savedDecks = new ArrayList<>();
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(directory)) {
            for (Path deckPath : stream) {
                savedDecks.add(deckPath.getFileName().toString());
            }
            if (savedDecks.isEmpty()) { return null;}
            return savedDecks;
        }
        catch (IOException ex) {
            return null;
        }
    }

    @Override
    public boolean existsByName(String name) { return this.deckDataAccessObject.existsByName(name);}

    public static void deleteDeck(String name) {
        try {
            Files.deleteIfExists(DIRECTORY.resolve(name + ".json"));
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
