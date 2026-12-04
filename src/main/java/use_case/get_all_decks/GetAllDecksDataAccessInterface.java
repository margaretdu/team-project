package use_case.get_all_decks;

import entity.Deck;

import java.util.List;

/**
 * DAO interface for the GetAllDecks Use Case.
 */
public interface GetAllDecksDataAccessInterface {

    /**
     * @return a list of all available flashcard decks
     */
    List<Deck> getAllDecks();

    /**
     * Checks if there are any available flashcard decks.
     * @return false if there are available flashcard decks and true otherwise.
     */
    boolean noAvailableDecks();
}
