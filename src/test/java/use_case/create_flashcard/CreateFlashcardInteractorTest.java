package use_case.create_flashcard;

import entity.Flashcard;
import entity.FlashcardFactory;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CreateFlashcardInteractorTest {

    private static class TestMockFlashcardDataAccessObject
            implements CreateFlashcardFlashcardDataAccessInterface {

        private final List<Flashcard> flashcards = new ArrayList<>();
        private boolean questionExists;

        @Override
        public boolean existsByQuestion(String name, String question) {
            if (questionExists) {
                return true;
            }

            for (Flashcard flashcard : flashcards) {
                if (flashcard.getQuestion().equals(question)) {
                    return true;
                }
            }
            return false;
        }

        @Override
        public void save(String name, Flashcard flashcard) {
            flashcards.add(flashcard);
        }
    }

    // presenter
    private static class OutputRecorder implements CreateFlashcardOutputBoundary {
        CreateFlashcardOutputData success;
        String failure;

        @Override
        public void prepareSuccessView(CreateFlashcardOutputData outputData) {
            success = outputData;
        }

        @Override
        public void prepareFailView(String errorMessage) {
            failure = errorMessage;
        }

        @Override
        public void switchToHomescreenView() {
            // do not need to test
        }

        @Override
        public void switchToCreateFlashcardView(String name) {
            // do not need to test
        }
    }

    @Test
    void successTest() {
        TestMockFlashcardDataAccessObject flashcards =
                new TestMockFlashcardDataAccessObject();

        OutputRecorder recorder = new OutputRecorder();

        CreateFlashcardInputData inputData =
                new CreateFlashcardInputData(
                        "What is Java?",
                        "A programming language",
                        "CSC207H1"
                );

        CreateFlashcardInputBoundary interactor =
                new CreateFlashcardInteractor(
                        flashcards,
                        recorder,
                        new FlashcardFactory()
                );

        interactor.execute(inputData);

        assertNotNull(recorder.success);
        assertEquals("What is Java?", recorder.success.getQuestion());
        assertEquals("A programming language", recorder.success.getAnswer());

        assertNull(recorder.failure);
        assertEquals(1, flashcards.flashcards.size());
    }

    @Test
    void duplicateQuestionTest() {
        TestMockFlashcardDataAccessObject flashcards =
                new TestMockFlashcardDataAccessObject();

        flashcards.questionExists = true;

        OutputRecorder recorder = new OutputRecorder();

        CreateFlashcardInputData inputData =
                new CreateFlashcardInputData(
                        "What is Java?",
                        "A programming language",
                        "CSC207H1"
                );

        CreateFlashcardInputBoundary interactor =
                new CreateFlashcardInteractor(
                        flashcards,
                        recorder,
                        new FlashcardFactory()
                );

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals(
                "Flashcard with this question already exists.",
                recorder.failure
        );

        assertEquals(0, flashcards.flashcards.size());
    }

    @Test
    void emptyQuestionTest() {
        TestMockFlashcardDataAccessObject flashcards =
                new TestMockFlashcardDataAccessObject();

        OutputRecorder recorder = new OutputRecorder();

        CreateFlashcardInputData inputData =
                new CreateFlashcardInputData(
                        "",
                        "A programming language",
                        "CSC207H1"
                );

        CreateFlashcardInputBoundary interactor =
                new CreateFlashcardInteractor(
                        flashcards,
                        recorder,
                        new FlashcardFactory()
                );

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals("Question cannot be empty", recorder.failure);

        assertEquals(0, flashcards.flashcards.size());
    }

    @Test
    void emptyAnswerTest() {
        TestMockFlashcardDataAccessObject flashcards =
                new TestMockFlashcardDataAccessObject();

        OutputRecorder recorder = new OutputRecorder();

        CreateFlashcardInputData inputData =
                new CreateFlashcardInputData(
                        "What is Java?",
                        "   ",
                        "CSC207H1"
                );

        CreateFlashcardInputBoundary interactor =
                new CreateFlashcardInteractor(
                        flashcards,
                        recorder,
                        new FlashcardFactory()
                );

        interactor.execute(inputData);

        assertNull(recorder.success);
        assertNotNull(recorder.failure);
        assertEquals("Answer cannot be empty", recorder.failure);

        assertEquals(0, flashcards.flashcards.size());
    }
}
