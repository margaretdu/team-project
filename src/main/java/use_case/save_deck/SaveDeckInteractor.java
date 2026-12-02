package use_case.save_deck;

import entity.Deck;

/**
 * The Save Deck Interactor.
 */
public class SaveDeckInteractor implements SaveDeckInputBoundary {
    private final SaveDeckDataAccessInterface deckDataAccessObject;

    public SaveDeckInteractor(SaveDeckDataAccessInterface saveDeckDataAccessInterface) {
        this.deckDataAccessObject = saveDeckDataAccessInterface;
    }

    @Override
    public void execute(SaveDeckInputData saveDeckInputData) {
        Deck deck = deckDataAccessObject.getDeck(saveDeckInputData.getDeckName());
        deckDataAccessObject.save(deck, deck.getName());
    }
}
