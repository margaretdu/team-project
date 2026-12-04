package use_case.save_deck;

import entity.Deck;

/**
 * DAO interface for the Save Data use case
 */
public interface SaveDeckDataAccessInterface {
    /**
     * Gives the deck with the given name.
     * @param name the name of the deck to search for
     * @return the deck with the given name
     */
    Deck getDeck(String name);

    /**
     * Saves the deck.
     * @param deck the deck to save
     * @param filename the name of the file the deck will be saved in
     * @return true if the deck was successfully saved, otherwise return false
     */
    boolean save(Deck deck, String filename);

    /**
     * Saves the deck to the directory pointed to by the given path.
     * @param deck the deck to save
     * @param filename the name of the file the deck will be saved in
     * @param directoryPath the path to the directory the deck will be saved in
     * @return true if the deck was successfully saved, otherwise return false
     */
    boolean saveByPath(Deck deck, String filename, String directoryPath);
}
