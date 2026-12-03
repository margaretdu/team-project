package use_case.import_deck;

/**
 * Input Boundary for actions which are related to importing decks.
 */
public interface ImportDeckInputBoundary {

    /**
     * Executes the import deck use case.
     * @param data the input data
     */
    void execute(ImportDeckInputData data);
}
