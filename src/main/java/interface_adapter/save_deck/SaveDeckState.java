package interface_adapter.save_deck;

public class SaveDeckState {
    private boolean success;
    private String successString;
    private String deckError;

    public boolean getSuccess() { return success;}

    public void setSuccess(boolean success) { this.success = success;}

    public String getSuccessString() { return successString;}

    public void setSuccessString(String successString) { this.successString = successString;}

    public String getDeckError() { return deckError;}

    public void setDeckError(String deckError) { this.deckError = deckError;}
}
