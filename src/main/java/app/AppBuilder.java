package app;

import data_access.DeckDataAccessObject;
import data_access.FileDataAccessObject;
import entity.DeckFactory;
import entity.FlashcardFactory;
import interface_adapter.ViewManagerModel;
import interface_adapter.define_highlighted.DefineHighlightedController;
import interface_adapter.define_highlighted.DefineHighlightedPresenter;
import interface_adapter.define_highlighted.DefineHighlightedViewModel;
import interface_adapter.create_deck.CreateDeckController;
import interface_adapter.create_deck.CreateDeckPresenter;
import interface_adapter.create_deck.CreateDeckViewModel;
import interface_adapter.create_flashcard.CreateFlashcardController;
import interface_adapter.create_flashcard.CreateFlashcardPresenter;
import interface_adapter.create_flashcard.CreateFlashcardViewModel;
import interface_adapter.get_all_decks.GetAllDecksController;
import interface_adapter.get_all_decks.GetAllDecksPresenter;
import interface_adapter.get_all_decks.GetAllDecksViewModel;
import interface_adapter.get_all_saved_decks.GetAllSavedDecksController;
import interface_adapter.get_all_saved_decks.GetAllSavedDecksPresenter;
import interface_adapter.get_all_saved_decks.GetAllSavedDecksViewModel;
import interface_adapter.get_deck.GetDeckController;
import interface_adapter.get_deck.GetDeckPresenter;
import interface_adapter.get_deck.deck_view.GetDeckViewModel;
import interface_adapter.get_deck.study_view.StudyViewModel;
import interface_adapter.import_deck.ImportDeckController;
import interface_adapter.import_deck.ImportDeckPresenter;
import interface_adapter.import_deck.ImportDeckViewModel;
import interface_adapter.save_deck.SaveDeckController;
import interface_adapter.save_deck.SaveDeckPresenter;
import interface_adapter.save_deck.SaveDeckViewModel;
import use_case.create_deck.CreateDeckInputBoundary;
import use_case.create_deck.CreateDeckInteractor;
import use_case.create_deck.CreateDeckOutputBoundary;
import use_case.create_flashcard.CreateFlashcardInputBoundary;
import use_case.create_flashcard.CreateFlashcardInteractor;
import use_case.create_flashcard.CreateFlashcardOutputBoundary;
import use_case.define_highlighted.DefineHighlightedInputBoundary;
import use_case.define_highlighted.DefineHighlightedInteractor;
import use_case.define_highlighted.DefineHighlightedOutputBoundary;
import use_case.get_all_decks.GetAllDecksInputBoundary;
import use_case.get_all_decks.GetAllDecksInteractor;
import use_case.get_all_decks.GetAllDecksOutputBoundary;
import use_case.get_all_saved_decks.GetAllSavedDecksInputBoundary;
import use_case.get_all_saved_decks.GetAllSavedDecksInteractor;
import use_case.get_all_saved_decks.GetAllSavedDecksOutputBoundary;
import use_case.get_deck.GetDeckInputBoundary;
import use_case.get_deck.GetDeckInteractor;
import use_case.get_deck.GetDeckOutputBoundary;
import use_case.import_deck.ImportDeckInputBoundary;
import use_case.import_deck.ImportDeckInteractor;
import use_case.import_deck.ImportDeckOutputBoundary;
import use_case.save_deck.SaveDeckInputBoundary;
import use_case.save_deck.SaveDeckInteractor;
import use_case.save_deck.SaveDeckOutputBoundary;
import view.*;
import view.deck_view.DeckView;
import view.deck_view.StudyView;
import interface_adapter.delete_flashcard.DeleteFlashcardController;
import interface_adapter.delete_flashcard.DeleteFlashcardPresenter;
import interface_adapter.delete_flashcard.DeleteFlashcardViewModel;
import use_case.delete_flashcard.DeleteFlashcardInputBoundary;
import use_case.delete_flashcard.DeleteFlashcardInteractor;
import use_case.delete_flashcard.DeleteFlashcardOutputBoundary;
import interface_adapter.delete_deck.DeleteDeckController;
import interface_adapter.delete_deck.DeleteDeckPresenter;
import interface_adapter.delete_deck.DeleteDeckViewModel;
import use_case.delete_deck.DeleteDeckInputBoundary;
import use_case.delete_deck.DeleteDeckInteractor;
import use_case.delete_deck.DeleteDeckOutputBoundary;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class AppBuilder {
    private final JPanel cardPanel = new JPanel();
    private final CardLayout cardLayout = new CardLayout();
    final DeckFactory deckFactory = new DeckFactory();
    final ViewManagerModel viewManagerModel = new ViewManagerModel();

    // for defineHighlighted dialog
    private final JPanel rightClickPanel = new JPanel();

    // initializing this adds it as a listener to viewManagerModel so this line is needed
    private final ViewManager viewManager = new ViewManager(cardPanel, cardLayout, viewManagerModel);

    // DAO version using local file storage
    final DeckDataAccessObject deckDataAccessObject = new DeckDataAccessObject(deckFactory);
    final FileDataAccessObject fileDataAccessObject = new FileDataAccessObject(deckDataAccessObject);

    private HomescreenView homescreenView;
    private GetAllDecksViewModel getAllDecksViewModel;

    private DeckView deckView;
    private GetDeckViewModel getDeckViewModel;
    private SaveDeckViewModel saveDeckViewModel;

    private StudyView studyView;
    private StudyViewModel studyViewModel;

    private DefineHighlightedView defineHighlightedView;
    private DefineHighlightedViewModel defineHighlightedViewModel;

    private CreateFlashcardView createFlashcardView;
    private CreateFlashcardViewModel createFlashcardViewModel;

    private CreateDeckView createDeckView;
    private CreateDeckViewModel createDeckViewModel;

    private ImportView importView;
    private GetAllSavedDecksViewModel getAllSavedDecksViewModel;
    private ImportDeckViewModel importDeckViewModel;

    private DeleteFlashcardViewModel deleteFlashcardViewModel;

    private DeleteDeckViewModel deleteDeckViewModel;

    public AppBuilder() {
        cardPanel.setLayout(cardLayout);
    }

    public AppBuilder addHomescreenView() {
        getAllDecksViewModel = new GetAllDecksViewModel();
        homescreenView = new HomescreenView(getAllDecksViewModel);
        cardPanel.add(homescreenView, GetAllDecksViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addDeckView() {
        getDeckViewModel = new GetDeckViewModel();
        deckView = new DeckView(getDeckViewModel);
        cardPanel.add(deckView, GetDeckViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addStudyView() {
        studyViewModel = new StudyViewModel();
        studyView = new StudyView(studyViewModel);
        cardPanel.add(studyView, StudyViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addDefineHighlightedView() {
        defineHighlightedViewModel = new DefineHighlightedViewModel();
        defineHighlightedView = new DefineHighlightedView(defineHighlightedViewModel);
        rightClickPanel.add(defineHighlightedView, DefineHighlightedViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addCreateDeckView() {
        createDeckViewModel = new CreateDeckViewModel();
        createDeckView = new CreateDeckView(createDeckViewModel);
        cardPanel.add(createDeckView, CreateDeckViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addCreateFlashcardView(){
        createFlashcardViewModel = new CreateFlashcardViewModel();
        createFlashcardView = new CreateFlashcardView(createFlashcardViewModel);
        cardPanel.add(createFlashcardView, CreateFlashcardViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addImportView() {
        getAllSavedDecksViewModel = new GetAllSavedDecksViewModel();
        importDeckViewModel = new ImportDeckViewModel();
        importView = new ImportView(getAllSavedDecksViewModel, importDeckViewModel);
        cardPanel.add(importView, GetAllSavedDecksViewModel.VIEW_NAME);
        return this;
    }

    public AppBuilder addGetAllDecksUseCase() {
        final GetAllDecksOutputBoundary getAllDecksOutputBoundary = new GetAllDecksPresenter(viewManagerModel,
                getAllDecksViewModel);
        final GetAllDecksInputBoundary getAllDecksInteractor = new GetAllDecksInteractor(
                deckDataAccessObject, getAllDecksOutputBoundary);

        GetAllDecksController controller = new GetAllDecksController(getAllDecksInteractor);
        homescreenView.setGetAllDecksController(controller);
        deckView.setGetAllDecksController(controller);
        studyView.setGetAllDecksController(controller);
        createDeckView.setGetAllDecksController(controller);
        importView.setGetAllDecksController(controller);
        return this;
    }

    public AppBuilder addGetDeckUseCase() {
        final GetDeckOutputBoundary getDeckOutputBoundary = new GetDeckPresenter(viewManagerModel,
                getAllDecksViewModel, getDeckViewModel, studyViewModel);

        final GetDeckInputBoundary getDeckInteractor = new GetDeckInteractor(
                deckDataAccessObject, getDeckOutputBoundary);

        GetDeckController controller = new GetDeckController(getDeckInteractor);
        deckView.setGetDeckController(controller);
        studyView.setGetDeckController(controller);
        homescreenView.setGetDeckController(controller);
        createFlashcardView.setGetDeckController(controller);
        return this;
    }

    public AppBuilder addCreateFlashcardUseCase() {
        final CreateFlashcardOutputBoundary createFlashcardOutputBoundary = new CreateFlashcardPresenter(viewManagerModel,
                createFlashcardViewModel);
        FlashcardFactory flashcardFactory = new FlashcardFactory();
        final CreateFlashcardInputBoundary createFlashcardInteractor = new CreateFlashcardInteractor(
                deckDataAccessObject, createFlashcardOutputBoundary, flashcardFactory);

        CreateFlashcardController controller = new CreateFlashcardController(createFlashcardInteractor);
        createFlashcardView.setCreateFlashcardController(controller);
        deckView.setCreateFlashcardController(controller);
        return this;
    }

    public AppBuilder addCreateDeckUseCase() {
        final CreateDeckOutputBoundary createDeckOutputBoundary = new CreateDeckPresenter(viewManagerModel,
                createDeckViewModel);
        final CreateDeckInputBoundary createDeckInteractor = new CreateDeckInteractor(
                deckDataAccessObject, createDeckOutputBoundary, new DeckFactory());

        CreateDeckController controller = new CreateDeckController(createDeckInteractor);
        createDeckView.setCreateDeckController(controller);
        homescreenView.setCreateDeckController(controller);
        return this;
    }

    public AppBuilder addSaveDeckUseCase() {
        saveDeckViewModel = new SaveDeckViewModel();
        deckView.addSaveDeckViewModel(saveDeckViewModel);
        deckView.setSaveDeckController(buildSaveDeckController(saveDeckViewModel));

        saveDeckViewModel = new SaveDeckViewModel();
        homescreenView.addSaveDeckViewModel(saveDeckViewModel);
        homescreenView.setSaveDeckController(buildSaveDeckController(saveDeckViewModel));

        return this;
    }

    public SaveDeckController buildSaveDeckController(SaveDeckViewModel saveDeckViewModel) {
        final SaveDeckOutputBoundary saveDeckOutputBoundary = new SaveDeckPresenter(saveDeckViewModel);
        final SaveDeckInputBoundary saveDeckInteractor = new SaveDeckInteractor(fileDataAccessObject,
                saveDeckOutputBoundary);

        return new SaveDeckController(saveDeckInteractor);
    }

    public AppBuilder addGetAllSavedDecksUseCase() {
        final GetAllSavedDecksOutputBoundary getAllSavedDecksOutputBoundary =
                new GetAllSavedDecksPresenter(getAllSavedDecksViewModel, viewManagerModel);
        final GetAllSavedDecksInputBoundary getAllSavedDecksInteractor =
                new GetAllSavedDecksInteractor(fileDataAccessObject, getAllSavedDecksOutputBoundary);

        GetAllSavedDecksController controller = new GetAllSavedDecksController(getAllSavedDecksInteractor);
        importView.setGetAllSavedDecksController(controller);
        homescreenView.setGetAllSavedDecksController(controller);
        return this;
    }

    public AppBuilder addImportDeckUseCase() {
        final ImportDeckOutputBoundary importDeckOutputBoundary = new ImportDeckPresenter(importDeckViewModel);
        final ImportDeckInputBoundary importDeckInteractor = new ImportDeckInteractor(fileDataAccessObject,
                importDeckOutputBoundary);

        ImportDeckController controller = new ImportDeckController(importDeckInteractor);
        importView.setImportDeckController(controller);
        return this;
    }

    public AppBuilder addDefineHighlightedUseCase() {
        final DefineHighlightedOutputBoundary defineHighlightedPresenter = new DefineHighlightedPresenter(
                defineHighlightedViewModel);

        final DefineHighlightedInputBoundary defineHighlightedInteractor = new DefineHighlightedInteractor(
                defineHighlightedPresenter);

        DefineHighlightedController controller = new DefineHighlightedController(defineHighlightedInteractor);
        // deckView.setDefineHighlightedController(controller);
        defineHighlightedView.setDefineHighlightedController(controller);
        return this;
    }

    public AppBuilder addDeleteFlashcardUseCase() {
        deleteFlashcardViewModel = new DeleteFlashcardViewModel();

        final DeleteFlashcardOutputBoundary deleteFlashcardOutputBoundary =
                new DeleteFlashcardPresenter(deleteFlashcardViewModel);

        final DeleteFlashcardInputBoundary deleteFlashcardInteractor =
                new DeleteFlashcardInteractor(
                        deckDataAccessObject,
                        deleteFlashcardOutputBoundary
                );

        DeleteFlashcardController controller =
                new DeleteFlashcardController(deleteFlashcardInteractor);

        deckView.setDeleteFlashcardController(controller);

        return this;
    }

    public AppBuilder addDeleteDeckUseCase() {

        deleteDeckViewModel = new DeleteDeckViewModel();

        final DeleteDeckOutputBoundary deleteDeckOutputBoundary =
                new DeleteDeckPresenter(deleteDeckViewModel);

        final DeleteDeckInputBoundary deleteDeckInteractor =
                new DeleteDeckInteractor(
                        deckDataAccessObject,
                        deleteDeckOutputBoundary
                );

        DeleteDeckController controller =
                new DeleteDeckController(deleteDeckInteractor);

        homescreenView.setDeleteDeckController(controller);

        return this;
    }

    // set taskbar and window icon
    public void addAppIcon(JFrame frame) {
        URL iconURL = getClass().getResource("/StudyWizardIcon.png");
        if (iconURL != null) {
            ImageIcon icon = new ImageIcon(iconURL);
            frame.setIconImage(icon.getImage());
        }
    }

    // add icon panel to side of app
    public JPanel addIconPanel() {
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        titlePanel.setBackground(AppTheme.BG_SECONDARY);

        int size = 40;
        ImageIcon rawIcon = new ImageIcon("src/main/resources/StudyWizardIcon.png");
        Image scaledImg = rawIcon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);
        ImageIcon squareIcon = new ImageIcon(scaledImg);

        JLabel icon = new JLabel(squareIcon);
        icon.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));

        titlePanel.add(icon);
        return titlePanel;
    }

    public JFrame build() {
        final JFrame application = new JFrame("StudyWizard");
        final JDialog rightClickDialog = new JDialog(application);

        application.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        application.setLayout(new BoxLayout(application.getContentPane(), BoxLayout.X_AXIS));
        application.add(addIconPanel());
        application.add(cardPanel);
        rightClickDialog.add(rightClickPanel);
        addAppIcon(application);

        viewManagerModel.setState(GetAllDecksViewModel.VIEW_NAME);
        viewManagerModel.notifyViewChanged();

        // initial execution of GetAllDecksUseCase when program starts
        homescreenView.initialExecuteGetAllDecks();

        return application;
    }

    // makes java swing look more modern, has gui match the operating system
    public void setGUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) { /* if not supported then ignore */}
    }
}
