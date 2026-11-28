package use_case.define_highlighted;

import api.DictionaryInteractor;

public class DefineHighlightedInteractor implements DefineHighlightedInputBoundary{
    // Constants

    private final DefineHighlightedOutputBoundary defineHighlightedPresenter;

    public DefineHighlightedInteractor(DefineHighlightedOutputBoundary presenter) {
        this.defineHighlightedPresenter = presenter;
    }

    @Override
    public void execute(DefineHighlightedInputData inputData) {
        final String word = inputData.getWord();
        DictionaryInteractor interactor = new DictionaryInteractor(word);
        final String definition = interactor.GetDefinition();

        DefineHighlightedOutputData outputData = new DefineHighlightedOutputData(word, definition);

        defineHighlightedPresenter.prepareSuccessView(outputData);

    }
}
