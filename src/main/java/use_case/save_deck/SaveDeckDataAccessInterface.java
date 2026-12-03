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
}
