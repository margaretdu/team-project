package data_access;

import entity.Deck;
import entity.DeckFactory;
import entity.Flashcard;
import org.json.JSONException;
import use_case.create_deck.CreateDeckDataAccessInterface;
import use_case.create_flashcard.CreateFlashcardFlashcardDataAccessInterface;
import use_case.delete_deck.DeleteDeckDataAccessInterface;
import use_case.delete_flashcard.DeleteFlashcardDataAccessInterface;
import use_case.get_all_decks.GetAllDecksDataAccessInterface;
import use_case.get_deck.GetDeckDataAccessInterface;

import java.io.File;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;

/**
 * DAO for storing deck data.
 */
public class DeckDataAccessObject implements CreateDeckDataAccessInterface,
                                             CreateFlashcardFlashcardDataAccessInterface,
                                             GetAllDecksDataAccessInterface,
                                             GetDeckDataAccessInterface,
                                            DeleteFlashcardDataAccessInterface,
                                            DeleteDeckDataAccessInterface {

    private final JSONDataAccessObject jsonDataAccessObject;
    private final List<Deck> decks;
    private final DeckFactory deckFactory;
    private final Path directory;
    private static final String FILE_EXTENSION = ".json";

    public DeckDataAccessObject(DeckFactory deckFactory) {
        this.jsonDataAccessObject = new JSONDataAccessObject(deckFactory);
        this.decks = new ArrayList<>();
        this.deckFactory = deckFactory;
        this.directory = Path.of("saved_decks");

        File folder = new File(directory.toString());
        if (!folder.exists() || !folder.isDirectory()) { return; }

        File[] files = folder.listFiles();
        if (files == null) { return; }

        for (File file : files) {
            if (file.isFile() && file.getName().endsWith(FILE_EXTENSION)) {
                String name = file.getName();

                try {
                    Deck deck = jsonDataAccessObject.get(directory.resolve(name));

                    if (deck != null) {
                        this.decks.add(deck);
                    }
                } catch (JSONException ex) { /* If unable to parse JSON do not add deck */ }
            }
        }
    }

    @Override
    public boolean existsByName(String name) {
        for (int i = 0; i < decks.size(); i++) {
            if (decks.get(i).getName().equals(name)) { return true; }
        }
        return false;
    }

    @Override
    public void save(Deck deck) {
        this.decks.add(deck);
        jsonDataAccessObject.save(deck, deck.getName() + FILE_EXTENSION, directory);
    }

    @Override
    public Deck getDeck(String name) {
        for (int i = 0; i < decks.size(); i++) {
            if (decks.get(i).getName().equals(name)) { return decks.get(i); }
        }
        return null;
    }

    @Override
    public boolean existsByQuestion(String name, String question) {
        if (!existsByName(name)) { return false; }
        List<Flashcard> flashcards = getDeck(name).getFlashcards();

        for (int i = 0; i < flashcards.size(); i++) {
            if (flashcards.get(i).getQuestion().equals(question)) { return true; }
        }
        return false;
    }

    @Override
    public void save(String name, Flashcard flashcard) {
        if (!existsByName(name)) { return; }
        Deck deck = getDeck(name);
        deck.addFlashcard(flashcard);
        jsonDataAccessObject.save(deck, deck.getName() + FILE_EXTENSION, directory);
    }

    @Override
    public List<Deck> getAllDecks() {
        return this.decks;
    }

    @Override
    public boolean noAvailableDecks() {
        return this.decks.isEmpty();
    }

    @Override
    public boolean deckExists(String name) {
        return existsByName(name);
    }

    public DeckFactory getDeckFactory() {
        return this.deckFactory;
    }

    @Override
    public void deleteFlashcard(String deckName, String question) {
        Deck deck = getDeck(deckName);

        if (deck != null) {
            deck.removeFlashcard(question);
        }
        jsonDataAccessObject.save(deck, deck.getName() + FILE_EXTENSION, directory);
    }

    @Override
    public void deleteDeck(String name) {
        decks.removeIf(deck -> deck.getName().equals(name));
        jsonDataAccessObject.deleteDeck(name, directory);
    }
}
