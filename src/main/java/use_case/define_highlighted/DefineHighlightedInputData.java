package use_case.define_highlighted;

/**
 *  InputData class for the DefineHighlighted use case. Holds the word that needs to be defined.
 */
public class DefineHighlightedInputData{
    private final String word;

    public DefineHighlightedInputData(String word) {
        this.word = word;
    }

    /**
     * Gets the words stored in the InputData object
     * @return
     */
    String getWord() { return word; }
}
