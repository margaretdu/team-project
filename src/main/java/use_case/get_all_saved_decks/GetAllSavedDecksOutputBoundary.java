package use_case.get_all_saved_decks;

/**
 * The output boundary for the Get All Saved Decks Use Case.
 */
public interface GetAllSavedDecksOutputBoundary {
    /**
     * Prepares the success view for the Get All Saved Decks Use Case.
     * @param outputData the output data
     */
    void prepareSuccessView(GetAllSavedDecksOutputData outputData);

    /**
     * Prepares the empty view for the Get All Saved Decks Use Case.
     * @param errorMessage the explanation of the failure
     */
    void prepareEmptyView(String errorMessage);

    /**
     * Switches to the Homescreen View.
     */
    void switchToHomescreenView();

    /**
     * Switches to the Import View.
     */
    void switchToImportView();
}
