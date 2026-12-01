package use_case.create_deck;

import entity.Deck;
import entity.DeckFactory;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CreateDeckInteractorTest {

    private static class TestMockCreateDeckDataAccessObject
            implements CreateDeckDataAccessInterface {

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
        public void save(Deck deck) {
            decks.add(deck);
        }
    }

    private static class OutputRecorder implements CreateDeckOutputBoundary {

        private CreateDeckOutputData success;
        private String failure;

        @Override
        public void prepareSuccessView(CreateDeckOutputData outputData) {
            success = outputData;
        }

        @Override
        public void prepareFailView(String errorMessage) {
            failure = errorMessage;
        }

        @Override
        public void switchToHomescreenView() {
        }

        @Override
        public void switchToCreateDeckView() {
        }
    }

    @Test
    void successTest() {
        TestMockCreateDeckDataAccessObject dataAccess =
                new TestMockCreateDeckDataAccessObject();
        OutputRecorder output = new OutputRecorder();

        CreateDeckInputData input = new CreateDeckInputData("CSC207H1");

        CreateDeckInteractor interactor =
                new CreateDeckInteractor(dataAccess, output, new DeckFactory());

        interactor.execute(input);

        assertNotNull(output.success);
        assertNull(output.failure);
        assertEquals("CSC207H1", output.success.getName());
        assertEquals(1, dataAccess.decks.size());
        assertEquals("CSC207H1", dataAccess.decks.get(0).getName());
    }

    @Test
    void emptyNameTest() {
        TestMockCreateDeckDataAccessObject dataAccess =
                new TestMockCreateDeckDataAccessObject();
        OutputRecorder output = new OutputRecorder();

        CreateDeckInputData input = new CreateDeckInputData("   ");

        CreateDeckInteractor interactor =
                new CreateDeckInteractor(dataAccess, output, new DeckFactory());

        interactor.execute(input);

        assertNull(output.success);
        assertEquals("Name cannot be empty", output.failure);
        assertEquals(0, dataAccess.decks.size());
    }

    @Test
    void duplicateNameTest() {
        TestMockCreateDeckDataAccessObject dataAccess =
                new TestMockCreateDeckDataAccessObject();
        dataAccess.save(new Deck("CSC207H1"));

        OutputRecorder output = new OutputRecorder();

        CreateDeckInputData input = new CreateDeckInputData("CSC207H1");

        CreateDeckInteractor interactor =
                new CreateDeckInteractor(dataAccess, output, new DeckFactory());

        interactor.execute(input);

        assertNull(output.success);
        assertEquals("Deck with this name already exists.", output.failure);
        assertEquals(1, dataAccess.decks.size());
    }
}
