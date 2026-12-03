package interface_adapter.get_all_saved_decks;

import java.util.ArrayList;
import java.util.List;

public class GetAllSavedDecksViewModel {

    private GetAllSavedDecksState state = new GetAllSavedDecksState();

    private final List<GetAllSavedDecksViewModelListener> listeners = new ArrayList<>();

    public static final String VIEW_NAME = "get all saved decks";

    public GetAllSavedDecksState getState() { return this.state;}

    public void setState(GetAllSavedDecksState state) { this.state = state;}

    public void addListener(GetAllSavedDecksViewModelListener listener) { listeners.add(listener);}

    public void notifyStateChanged() {
        for (GetAllSavedDecksViewModelListener listener : listeners) { listener.stateChanged();}
    }
}
