package use_case.define_highlighted;

public class DefineHighlightedInteractorTest {

    private static class OutputRecorder implements DefineHighlightedOutputBoundary {
        private boolean success;
        private String error;

        @Override
        public void prepareSuccessView(DefineHighlightedOutputData outputData) { success = true; }

        @Override
        public void prepareFailView(String errorMessage) {
            success = false;
            error = errorMessage;
        }
    }
}
