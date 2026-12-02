package interface_adapter.save_deck;

import java.util.List;
import java.util.ArrayList;

public class SaveDeckViewModel {

    private SaveDeckState state = new SaveDeckState();

    private final List<SaveDeckViewModelListener> listeners = new ArrayList<>();

    public SaveDeckState getState() { return this.state;}

    public void setState(SaveDeckState state) { this.state = state;}

    public void addListener(SaveDeckViewModelListener listener) { listeners.add(listener);}

    public void notifyStateChanged() {
        for (SaveDeckViewModelListener listener : listeners) { listener.saveUpdate();}
    }
}
