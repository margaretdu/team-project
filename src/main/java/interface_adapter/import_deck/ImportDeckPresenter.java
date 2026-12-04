package interface_adapter.import_deck;

import use_case.import_deck.ImportDeckOutputBoundary;

/**
 * The Presenter for the Import Deck Use Case.
 */
public class ImportDeckPresenter implements ImportDeckOutputBoundary {

    private final ImportDeckViewModel importDeckViewModel;

    public ImportDeckPresenter(ImportDeckViewModel importDeckViewModel) {
        this.importDeckViewModel = importDeckViewModel;
    }

    @Override
    public void prepareSuccessView(String successString) {
        final ImportDeckState importDeckState = importDeckViewModel.getState();
        importDeckState.setSuccess(true);
        importDeckState.setSuccessString(successString);
        importDeckViewModel.notifyStateChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        final ImportDeckState importDeckState = importDeckViewModel.getState();
        importDeckState.setSuccess(false);
        importDeckState.setErrorMessage(errorMessage);
        importDeckViewModel.notifyStateChanged();
    }
}
