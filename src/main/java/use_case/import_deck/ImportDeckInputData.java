package use_case.import_deck;

/**
 * The Input Data for the Import Deck Use Case.
 */
public class ImportDeckInputData {

    private final String file;

    public ImportDeckInputData(String file) {
        this.file = file;
    }

    public String getFile() { return file;}
}
