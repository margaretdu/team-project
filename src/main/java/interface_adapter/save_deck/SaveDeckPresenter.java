package interface_adapter.save_deck;

import use_case.save_deck.SaveDeckOutputBoundary;

/**
 * The Presenter for the Save Deck Use Case.
 */
public class SaveDeckPresenter implements SaveDeckOutputBoundary {

    private final SaveDeckViewModel saveDeckViewModel;

    public SaveDeckPresenter(SaveDeckViewModel saveDeckViewModel) {
        this.saveDeckViewModel = saveDeckViewModel;
    }

    @Override
    public void prepareSuccessView(String successString) {
        final SaveDeckState saveDeckState = saveDeckViewModel.getState();
        saveDeckState.setSuccess(true);
        saveDeckState.setSuccessString(successString);
        saveDeckViewModel.notifyStateChanged();
    }

    @Override
    public void prepareFailView(String errorMessage) {
        final SaveDeckState saveDeckState = saveDeckViewModel.getState();
        saveDeckState.setSuccess(false);
        saveDeckState.setDeckError(errorMessage);
        saveDeckViewModel.notifyStateChanged();
    }
}
