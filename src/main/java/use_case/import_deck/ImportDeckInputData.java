package use_case.import_deck;

import java.nio.file.Path;

/**
 * The Input Data for the Import Deck Use Case.
 */
public class ImportDeckInputData {

    private final boolean isName;
    private final String file;
    private final Path path;

    public ImportDeckInputData(String file) {
        this.isName = true;
        this.file = file;
        this.path = null;
    }

    public ImportDeckInputData(Path path) {
        this.isName = false;
        this.file = null;
        this.path = path;
    }

    public boolean getIsName() { return isName;}

    public String getFile() { return file;}

    public Path getPath() { return path;}
}
