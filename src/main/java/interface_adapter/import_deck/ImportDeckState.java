package interface_adapter.import_deck;

public class ImportDeckState {

    private boolean success;
    private String successString;
    private String errorMessage;

    public boolean getSuccess() { return success;}

    public void setSuccess(boolean success) { this.success = success;}

    public String getSuccessString() { return successString;}

    public void setSuccessString(String successString) { this.successString = successString;}

    public String getErrorMessage() { return errorMessage;}

    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage;}
}
