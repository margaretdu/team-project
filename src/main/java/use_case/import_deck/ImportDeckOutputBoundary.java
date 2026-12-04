package use_case.import_deck;

/**
 * The output boundary for the Import Deck Use Case.
 */
public interface ImportDeckOutputBoundary {

    /**
     * Prepares the success view for the Import Deck Use Case.
     * @param successString the message to be displayed upon success
     */
    void prepareSuccessView(String successString);

    /**
     * Prepares the failure view for the Import Deck Use Case.
     * @param errorMessage the explanation of the failure
     */
    void prepareFailView(String errorMessage);
}
