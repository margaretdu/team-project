package interface_adapter.import_deck;

import java.util.ArrayList;
import java.util.List;

public class ImportDeckViewModel {

    private ImportDeckState state = new ImportDeckState();

    private final List<ImportDeckViewModelListener> listeners = new ArrayList<>();

    public ImportDeckState getState() { return this.state;}

    public void setState(ImportDeckState state) { this.state = state;}

    public void addListener(ImportDeckViewModelListener listener) { listeners.add(listener);}

    public void notifyStateChanged() {
        for (ImportDeckViewModelListener listener : listeners) { listener.importUpdate();}
    }
}
