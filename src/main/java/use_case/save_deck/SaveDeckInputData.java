package use_case.save_deck;

/**
 * The Input Data for the Save Deck USe Case.
 */
public class SaveDeckInputData {

    private final String deckName;

    public SaveDeckInputData(String deckName) {
        this.deckName = deckName;
    }

    String getDeckName() { return deckName;}
}
