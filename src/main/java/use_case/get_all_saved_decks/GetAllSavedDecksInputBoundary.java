package use_case.get_all_saved_decks;

/**
 * Input Boundary for actions which are related to getting all saved decks.
 */
public interface GetAllSavedDecksInputBoundary {

    /**
     * Executes the get all saved decks use case.
     */
    void execute();

    /**
     * Executes the switch to homescreen view use case.
     */
    void switchToHomescreenView();

    /**
     * Executes the switch to import view use case.
     */
    void switchToImportView();
}
