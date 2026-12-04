package interface_adapter.save_deck;

import use_case.save_deck.SaveDeckInputBoundary;
import use_case.save_deck.SaveDeckInputData;

/**
 * Controller for the Save Deck Use Case.
 */
public class SaveDeckController {

    private final SaveDeckInputBoundary saveDeckInteractor;

    public SaveDeckController(SaveDeckInputBoundary saveDeckInteractor) {
        this.saveDeckInteractor = saveDeckInteractor;
    }

    /**
     * Executes the Save Deck Use Case.
     * @param deckName the name of the deck to save
     */
    public void execute(String deckName) {
        final SaveDeckInputData saveDeckInputData = new SaveDeckInputData(deckName);

        saveDeckInteractor.execute(saveDeckInputData);
    }

    public void executeByPath(String deckName, String path) {
        final SaveDeckInputData saveDeckInputData = new SaveDeckInputData(deckName, path);

        saveDeckInteractor.execute(saveDeckInputData);
    }
}
