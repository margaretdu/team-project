package interface_adapter.get_all_saved_decks;

import interface_adapter.ViewManagerModel;
import interface_adapter.get_all_decks.GetAllDecksViewModel;
import use_case.get_all_saved_decks.GetAllSavedDecksOutputBoundary;
import use_case.get_all_saved_decks.GetAllSavedDecksOutputData;

import java.util.ArrayList;

/**
 * The Presenter for the Get All Saved Decks Use Case.
 */
public class GetAllSavedDecksPresenter implements GetAllSavedDecksOutputBoundary {

    private final GetAllSavedDecksViewModel getAllSavedDecksViewModel;
    private final ViewManagerModel viewManagerModel;

    public GetAllSavedDecksPresenter(GetAllSavedDecksViewModel getAllSavedDecksViewModel,
                                     ViewManagerModel viewManagerModel) {
        this.getAllSavedDecksViewModel = getAllSavedDecksViewModel;
        this.viewManagerModel = viewManagerModel;
    }

    @Override
    public void prepareSuccessView(GetAllSavedDecksOutputData data) {
        final GetAllSavedDecksState getAllSavedDecksState = getAllSavedDecksViewModel.getState();
        getAllSavedDecksState.setFiles(data.getFiles());
        getAllSavedDecksState.setSavedDecksError(null);
        getAllSavedDecksViewModel.notifyStateChanged();
    }

    @Override
    public void prepareEmptyView(String errorMessage) {
        final GetAllSavedDecksState getAllSavedDecksState = getAllSavedDecksViewModel.getState();
        getAllSavedDecksState.setFiles(new ArrayList<>());
        getAllSavedDecksState.setSavedDecksError(errorMessage);
        getAllSavedDecksViewModel.notifyStateChanged();
    }

    @Override
    public void switchToHomescreenView() {
        viewManagerModel.setState(GetAllDecksViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }

    @Override
    public void switchToImportView() {
        viewManagerModel.setState(GetAllSavedDecksViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();
    }
}
