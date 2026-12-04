package use_case.define_highlighted;

import org.junit.Test;
import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    public void successTest() {
        OutputRecorder output = new OutputRecorder();
        DefineHighlightedInputData input = new DefineHighlightedInputData("red");

        DefineHighlightedInteractor interactor = new DefineHighlightedInteractor(output);
        interactor.execute(input);

        assertTrue(output.success);
        assertNull(output.error);
    }

    @Test
    public void notRealWordTest() {
        OutputRecorder output = new OutputRecorder();
        DefineHighlightedInputData input = new DefineHighlightedInputData("ahdfjgjsgfjgjagdfsjgjadgjgsdfjhgf");

        DefineHighlightedInteractor interactor = new DefineHighlightedInteractor(output);
        interactor.execute(input);

        assertFalse(output.success);
        assertEquals("No dictionary entry found for ahdfjgjsgfjgjagdfsjgjadgjgsdfjhgf.", output.error);
    }

    @Test
    public void punctuationStripTest() {
        OutputRecorder output = new OutputRecorder();
        DefineHighlightedInputData input = new DefineHighlightedInputData("\"!Red.\"");

        DefineHighlightedInteractor interactor = new DefineHighlightedInteractor(output);
        interactor.execute(input);

        assertTrue(output.success);
    }
}
