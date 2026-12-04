package use_case.define_highlighted;

import api.DictionaryInteractor;

/**
 * Use Case interactor for the DefineHighlighted use case.
 */
public class DefineHighlightedInteractor implements DefineHighlightedInputBoundary{

    private final DefineHighlightedOutputBoundary defineHighlightedPresenter;

    public DefineHighlightedInteractor(DefineHighlightedOutputBoundary presenter) {
        this.defineHighlightedPresenter = presenter;
    }

    @Override
    public void execute(DefineHighlightedInputData inputData) {
        // gets the word to be defined
        final String word = inputData.getWord().replaceAll("^[^a-zA-Z0-9-]+|[^a-zA-Z0-9-]+$", "");

        // defines the word
        DictionaryInteractor interactor = new DictionaryInteractor(word);

        try {
            String definition = interactor.GetDefinition();
            if (definition != null && !definition.isEmpty()) {
                DefineHighlightedOutputData outputData = new DefineHighlightedOutputData(word, definition);
                // puts word + definition into an outputdata object
                defineHighlightedPresenter.prepareSuccessView(outputData);
            } else {
                defineHighlightedPresenter.prepareFailView("Word not found.");
            }
        } catch (Exception e) {
            defineHighlightedPresenter.prepareFailView("Word not found: \"" + word + "\"");
        }

    }
}
