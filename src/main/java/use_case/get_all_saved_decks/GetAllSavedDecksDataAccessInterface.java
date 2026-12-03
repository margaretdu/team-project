package use_case.get_all_saved_decks;

import java.util.List;

/**
 * DAO interface for the Get All Saved Decks use case
 */
public interface GetAllSavedDecksDataAccessInterface {

    /**
     * Returns a list of the names of all files representing saved decks.
     * @return the list of the names of all files representing saved decks or null if there are no such files.
     */
    List<String> getSavedDecks();
}