package use_case.delete_flashcard;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DeleteFlashcardInteractorTest {

    private static class TestMockDeleteFlashcardDataAccessObject
            implements DeleteFlashcardDataAccessInterface {

        private boolean deckExists = true;
        private String deletedDeckName;
        private String deletedQuestion;

        @Override
        public boolean deckExists(String name) {
            return deckExists;
        }

        @Override
        public void deleteFlashcard(String deckName, String question) {
            deletedDeckName = deckName;
            deletedQuestion = question;
        }
    }

    private static class OutputRecorder implements DeleteFlashcardOutputBoundary {

        private boolean success;
        private String failure;

        @Override
        public void prepareSuccessView() {
            success = true;
        }

        @Override
        public void prepareFailView(String error) {
            failure = error;
        }
    }

    @Test
    void successTest() {
        TestMockDeleteFlashcardDataAccessObject dataAccess =
                new TestMockDeleteFlashcardDataAccessObject();
        OutputRecorder output = new OutputRecorder();

        DeleteFlashcardInputData input =
                new DeleteFlashcardInputData("CSC207H1", "What is inheritance?");

        DeleteFlashcardInteractor interactor =
                new DeleteFlashcardInteractor(dataAccess, output);

        interactor.execute(input);

        assertTrue(output.success);
        assertNull(output.failure);
        assertEquals("CSC207H1", dataAccess.deletedDeckName);
        assertEquals("What is inheritance?", dataAccess.deletedQuestion);
    }

    @Test
    void deckDoesNotExistTest() {
        TestMockDeleteFlashcardDataAccessObject dataAccess =
                new TestMockDeleteFlashcardDataAccessObject();
        dataAccess.deckExists = false;

        OutputRecorder output = new OutputRecorder();

        DeleteFlashcardInputData input =
                new DeleteFlashcardInputData("CSC207H1", "What is inheritance?");

        DeleteFlashcardInteractor interactor =
                new DeleteFlashcardInteractor(dataAccess, output);

        interactor.execute(input);

        assertFalse(output.success);
        assertEquals("Deck does not exist", output.failure);
        assertNull(dataAccess.deletedQuestion);
    }
}
