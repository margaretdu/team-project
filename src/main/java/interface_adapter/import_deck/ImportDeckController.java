package interface_adapter.import_deck;

import use_case.import_deck.ImportDeckInputBoundary;
import use_case.import_deck.ImportDeckInputData;

import java.nio.file.Path;

/**
 * Controller for the Import Deck Use Case.
 */
public class ImportDeckController {

    private final ImportDeckInputBoundary importDeckInteractor;

    public ImportDeckController(ImportDeckInputBoundary importDeckInteractor) {
        this.importDeckInteractor = importDeckInteractor;
    }

    /**
     * Executes the Import Deck Use Case.
     * @param filename the name of the file representing the deck being imported
     */
    public void execute(String filename) {
        final ImportDeckInputData importDeckInputData = new ImportDeckInputData(filename);

        importDeckInteractor.execute(importDeckInputData);
    }

    /**
     * Executes the Import Deck By Path Use Case.
     * @param filePath the path to the file representing the deck being imported.
     */
    public void executeByPath(Path filePath) {
        final ImportDeckInputData importDeckInputData = new ImportDeckInputData(filePath);

        importDeckInteractor.execute(importDeckInputData);
    }
}
