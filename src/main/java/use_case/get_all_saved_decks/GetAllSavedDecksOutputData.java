package use_case.get_all_saved_decks;

import java.util.List;

public class GetAllSavedDecksOutputData {

    private final List<String> files;

    public GetAllSavedDecksOutputData(List<String> files) {
        this.files = files;
    }

    public List<String> getFiles() { return this.files;}
}
