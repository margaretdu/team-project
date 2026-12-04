package use_case.save_deck;

import entity.Deck;

/**
 * The Save Deck Interactor.
 */
public class SaveDeckInteractor implements SaveDeckInputBoundary {
    private final SaveDeckDataAccessInterface deckDataAccessObject;
    private final SaveDeckOutputBoundary deckPresenter;

    public SaveDeckInteractor(SaveDeckDataAccessInterface saveDeckDataAccessInterface,
                              SaveDeckOutputBoundary saveDeckOutputBoundary) {
        this.deckDataAccessObject = saveDeckDataAccessInterface;
        this.deckPresenter = saveDeckOutputBoundary;
    }

    @Override
    public void execute(SaveDeckInputData saveDeckInputData) {
        Deck deck = deckDataAccessObject.getDeck(saveDeckInputData.getDeckName());
        if (deck == null) {
            deckPresenter.prepareFailView("Deck could not be found. ");
            return;
        }
        boolean created;
        if (saveDeckInputData.getIsName()) { created = deckDataAccessObject.save(deck, deck.getName());}
        else { created = deckDataAccessObject.saveByPath(deck, deck.getName(), saveDeckInputData.getPath());}
        if (!created) {
            deckPresenter.prepareFailView("File with this deck's name cannot be created. ");
            return;
        }
        deckPresenter.prepareSuccessView("Deck successfully saved. ");
    }
}
