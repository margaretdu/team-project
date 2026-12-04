package use_case.save_deck;

/**
 * The output boundary for the Save Deck Use Case.
 */
public interface SaveDeckOutputBoundary {

    /**
     * Prepares the success view for the Save Deck Use Case.
     * @param successString the message to be displayed upon success
     */
    void prepareSuccessView(String successString);

    /**
     * Prepares the failure view for the Save Deck Use Case.
     * @param errorMessage the explanation of the failure
     */
    void prepareFailView(String errorMessage);
}
