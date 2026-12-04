package use_case.save_deck;

/**
 * The Input Data for the Save Deck USe Case.
 */
public class SaveDeckInputData {

    private final boolean isName;
    private final String deckName;
    private final String directoryPath;

    public SaveDeckInputData(String deckName) {
        this.isName = true;
        this.deckName = deckName;
        this.directoryPath = null;
    }

    public SaveDeckInputData(String deckName, String path) {
        this.isName = false;
        this.deckName = deckName;
        this.directoryPath = path;
    }

    boolean getIsName() { return isName;}

    String getDeckName() { return deckName;}

    String getPath() { return directoryPath;}
}
