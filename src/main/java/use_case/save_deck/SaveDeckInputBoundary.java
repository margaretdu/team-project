package use_case.save_deck;

/**
 * Input Boundary for actions which are related to saving the deck.
 */
public interface SaveDeckInputBoundary {

    /**
     * Executes the save deck use case.
     * @param saveDeckInputData the input data
     */
    void execute(SaveDeckInputData saveDeckInputData);
}
