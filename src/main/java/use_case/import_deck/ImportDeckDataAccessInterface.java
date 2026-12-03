package use_case.import_deck;

import entity.Deck;

/**
 * DAO interface for the Import Data use case
 */
public interface ImportDeckDataAccessInterface {
    /**
     * Adds the deck to the database.
     * @param deck the deck to add
     */
    void addDeck(Deck deck);
}
