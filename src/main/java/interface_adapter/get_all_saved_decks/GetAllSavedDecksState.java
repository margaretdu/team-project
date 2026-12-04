package interface_adapter.get_all_saved_decks;

import java.util.List;

public class GetAllSavedDecksState {

    private List<String> files;
    private String savedDecksError;

    public List<String> getFiles() { return files;}

    public void setFiles(List<String> files) { this.files = files;}

    public String getSavedDecksError() { return savedDecksError;}

    public void setSavedDecksError(String savedDecksError) { this.savedDecksError = savedDecksError;}
}
