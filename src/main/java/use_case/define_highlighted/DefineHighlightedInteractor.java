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
        final String word = inputData.getWord();

        // defines the word
        DictionaryInteractor interactor = new DictionaryInteractor(word);
        final String definition = interactor.GetDefinition();

        // puts word + definition into an outputdata object
        DefineHighlightedOutputData outputData = new DefineHighlightedOutputData(word, definition);

        defineHighlightedPresenter.prepareSuccessView(outputData);

    }
}
