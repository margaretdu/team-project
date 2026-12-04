package use_case.import_deck;

import entity.Deck;

/**
 * The Import Deck Interactor.
 */
public class ImportDeckInteractor implements ImportDeckInputBoundary {
    private final ImportDeckDataAccessInterface deckDataAccessObject;
    private final ImportDeckOutputBoundary deckPresenter;

    public ImportDeckInteractor(ImportDeckDataAccessInterface importDeckDataAccessInterface,
                                ImportDeckOutputBoundary importDeckOutputBoundary) {
        this.deckDataAccessObject = importDeckDataAccessInterface;
        this.deckPresenter = importDeckOutputBoundary;
    }

    @Override
    public void execute(ImportDeckInputData data) {
        Deck deck;
        if (data.getIsName()) { deck = deckDataAccessObject.get(data.getFile());}
        else { deck = deckDataAccessObject.getByPath(data.getPath());}
        if (deck == null) {
            deckPresenter.prepareFailView("File could not be retrieved or JSON failed to parse");
            return;
        }
        if (deck.getName() == null || deck.getName().trim().isEmpty()) {
            deckPresenter.prepareFailView("Name cannot be empty");
            return;
        }
        if (deckDataAccessObject.existsByName(deck.getName())) {
            deckPresenter.prepareFailView("Deck with this name already exists");
            return;
        }
        deckDataAccessObject.addDeck(deck);
        deckPresenter.prepareSuccessView("Deck successfully imported");
    }
}
