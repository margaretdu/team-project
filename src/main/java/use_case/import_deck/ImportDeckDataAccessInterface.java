package use_case.import_deck;

import entity.Deck;

import java.nio.file.Path;

/**
 * DAO interface for the Import Data use case
 */
public interface ImportDeckDataAccessInterface {
    /**
     * Adds the deck to the database.
     * @param deck the deck to add
     */
    void addDeck(Deck deck);

    /**
     * Returns the deck saved in the file with the given filename.
     * @param filename the filename of the file that the deck is saved in
     * @return the deck saved in the file with the given filename, or null if such a file does not exist
     * or the JSON could not be parsed.
     */
    Deck get(String filename);

    /**
     * Returns the deck saved in the file pointed to by the given filepath.
     * @param filePath the path to the file that the deck is saved in
     * @return the deck saved in the file pointed to by the given filepath, or null if such a file does not exist
     * or the JSON could not be parsed.
     */
    Deck getByPath(Path filePath);

    /**
     * Checks if the given deck name exists.
     * @param name the name to look for
     * @return true if a deck with the given name exists; false otherwise
     */
    boolean existsByName(String name);
}
