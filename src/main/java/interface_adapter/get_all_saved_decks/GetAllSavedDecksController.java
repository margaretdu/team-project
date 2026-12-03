package interface_adapter.get_all_saved_decks;

import use_case.get_all_saved_decks.GetAllSavedDecksInputBoundary;

/**
 * Controller for the Get All Saved Decks Use Case.
 */
public class GetAllSavedDecksController {

    private final GetAllSavedDecksInputBoundary getAllSavedDecksInteractor;

    public GetAllSavedDecksController(GetAllSavedDecksInputBoundary getAllSavedDecksInteractor) {
        this.getAllSavedDecksInteractor = getAllSavedDecksInteractor;
    }

    /**
     * Executes the Get All Saved Decks Use Case.
     */
    public void execute() { getAllSavedDecksInteractor.execute();}

    /**
     * Executes the "switch to HomescreenView" Use Case.
     */
    public void switchToHomescreenView() { getAllSavedDecksInteractor.switchToHomescreenView();}

    /**
     * Executes the "switch to ImportView" Use Case.
     */
    public void switchToImportView() { getAllSavedDecksInteractor.switchToImportView();}
}
