package use_case.get_all_saved_decks;

import java.util.List;

/**
 * The Get All Saved Decks Interactor.
 */
public class GetAllSavedDecksInteractor implements GetAllSavedDecksInputBoundary {
    private final GetAllSavedDecksDataAccessInterface deckDataAccessObject;
    private final GetAllSavedDecksOutputBoundary getAllSavedDecksPresenter;

    public GetAllSavedDecksInteractor(GetAllSavedDecksDataAccessInterface deckDataAccessInterface,
                                      GetAllSavedDecksOutputBoundary getAllSavedDecksOutputBoundary) {
        this.deckDataAccessObject = deckDataAccessInterface;
        this.getAllSavedDecksPresenter = getAllSavedDecksOutputBoundary;
    }

    @Override
    public void execute() {
        final List<String> files = deckDataAccessObject.getSavedDecks();
        if (files == null) {
            getAllSavedDecksPresenter.prepareEmptyView("No Saved Flashcard Decks available for import. ");
            return;
        }
        final GetAllSavedDecksOutputData getAllSavedDecksOutputData = new GetAllSavedDecksOutputData(files);
        getAllSavedDecksPresenter.prepareSuccessView(getAllSavedDecksOutputData);
    }

    @Override
    public void switchToHomescreenView() { getAllSavedDecksPresenter.switchToHomescreenView();}

    @Override
    public void switchToImportView() { getAllSavedDecksPresenter.switchToImportView();}
}
