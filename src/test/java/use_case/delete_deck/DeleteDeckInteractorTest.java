package use_case.delete_deck;

import entity.Deck;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DeleteDeckInteractorTest {

    private static class TestMockDeleteDeckDataAccessObject
            implements DeleteDeckDataAccessInterface {

        private List<Deck> decks = new ArrayList<>();

        @Override
        public boolean existsByName(String name) {
            for (Deck deck : decks) {
                if (deck.getName().equals(name)) {
                    return true;
                }
            }
            return false;
        }

        @Override
        public void deleteDeck(String name) {
            decks.removeIf(deck -> deck.getName().equals(name));
        }
    }

    private static class OutputRecorder implements DeleteDeckOutputBoundary {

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
        TestMockDeleteDeckDataAccessObject dataAccess =
                new TestMockDeleteDeckDataAccessObject();
        dataAccess.decks.add(new Deck("CSC207H1"));

        OutputRecorder output = new OutputRecorder();

        DeleteDeckInputData input = new DeleteDeckInputData("CSC207H1");

        DeleteDeckInteractor interactor =
                new DeleteDeckInteractor(dataAccess, output);

        interactor.execute(input);

        assertTrue(output.success);
        assertNull(output.failure);
        assertEquals(0, dataAccess.decks.size());
    }

    @Test
    void emptyNameTest() {
        TestMockDeleteDeckDataAccessObject dataAccess =
                new TestMockDeleteDeckDataAccessObject();
        OutputRecorder output = new OutputRecorder();

        DeleteDeckInputData input = new DeleteDeckInputData("   ");

        DeleteDeckInteractor interactor =
                new DeleteDeckInteractor(dataAccess, output);

        interactor.execute(input);

        assertFalse(output.success);
        assertEquals("Deck name cannot be empty.", output.failure);
        assertEquals(0, dataAccess.decks.size());
    }

    @Test
    void deckDoesNotExistTest() {
        TestMockDeleteDeckDataAccessObject dataAccess =
                new TestMockDeleteDeckDataAccessObject();
        OutputRecorder output = new OutputRecorder();

        DeleteDeckInputData input = new DeleteDeckInputData("CSC207H1");

        DeleteDeckInteractor interactor =
                new DeleteDeckInteractor(dataAccess, output);

        interactor.execute(input);

        assertFalse(output.success);
        assertEquals("Deck does not exist.", output.failure);
        assertEquals(0, dataAccess.decks.size());
    }
}
