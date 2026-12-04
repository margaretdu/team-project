package data_access;

import entity.Deck;
import use_case.get_all_saved_decks.GetAllSavedDecksDataAccessInterface;
import use_case.import_deck.ImportDeckDataAccessInterface;
import use_case.save_deck.SaveDeckDataAccessInterface;

import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

/**
 * DAO for deck data implemented using Files to persist the data.
 */
public class FileDataAccessObject implements SaveDeckDataAccessInterface,
                                             ImportDeckDataAccessInterface,
                                             GetAllSavedDecksDataAccessInterface {

    private final DeckDataAccessObject deckDataAccessObject;
    private final JSONDataAccessObject jsonDataAccessObject;
    private final Path directory;
    private final String FILE_EXTENSION;

    public FileDataAccessObject(DeckDataAccessObject deckDataAccessObject) {
        this.deckDataAccessObject = deckDataAccessObject;
        this.jsonDataAccessObject = new JSONDataAccessObject(deckDataAccessObject.getDeckFactory());
        this.directory = Path.of("import_export_decks");
        this.FILE_EXTENSION = ".json";
    }

    @Override
    public boolean save(Deck deck, String filename) {
        return jsonDataAccessObject.save(deck, filename + FILE_EXTENSION, directory);
    }

    @Override
    public boolean saveByPath(Deck deck, String filename, String directoryPath) {
        return jsonDataAccessObject.save(deck, filename + FILE_EXTENSION, Path.of(directoryPath));
    }

    @Override
    public Deck getDeck(String name) {
        return deckDataAccessObject.getDeck(name);
    }

    @Override
    public Deck get(String filename) {
        return jsonDataAccessObject.get(directory.resolve(filename));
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

    @Override
    public Deck getByPath(Path filePath) {
        return jsonDataAccessObject.get(filePath);
    }
}
