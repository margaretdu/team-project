package use_case.define_highlighted;

/**
 * OutputData object for DefineHighlighted use case.
 */

public class DefineHighlightedOutputData {
    private final String word;
    private final String definition;

    public DefineHighlightedOutputData(String word, String definition) {
        this.word = word;
        this.definition = definition;
    }

    /**
     * Returns the word stored in the OutputData object
     * @return
     */
    public String getWord() { return word; }

    /**
     * Returns the definition stored in the OutputData object
     */
    public String getDefinition() { return definition; }
}
