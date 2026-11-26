package view.deck_view;

import interface_adapter.define_highlighted.DefineHighlightedController;
import interface_adapter.create_flashcard.CreateFlashcardController;
import interface_adapter.get_all_decks.GetAllDecksController;
import interface_adapter.get_deck.GetDeckController;
import interface_adapter.get_deck.deck_view.GetDeckState;
import interface_adapter.get_deck.deck_view.GetDeckViewModel;
import interface_adapter.get_deck.deck_view.GetDeckViewModelListener;
import interface_adapter.save_deck.SaveDeckController;
import interface_adapter.save_deck.SaveDeckState;
import interface_adapter.save_deck.SaveDeckViewModel;
import interface_adapter.save_deck.SaveDeckViewModelListener;
import interface_adapter.delete_flashcard.DeleteFlashcardController;
import view.AppTheme;
import view.FormattedButton;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileSystemView;
import java.awt.*;
import java.awt.event.*;
import java.util.Map;
import java.util.List;

/**
 * The View for when the user is viewing a Deck.
 */
public class DeckView extends JPanel implements GetDeckViewModelListener, SaveDeckViewModelListener {

    private final GetDeckViewModel getDeckViewModel;
    private SaveDeckViewModel saveDeckViewModel;
    private final DefaultListModel<SwingDeck> deckModel = new DefaultListModel<>();

    private final JLabel deckName = new JLabel();
    private final JLabel cardCount = new JLabel();
    private final JLabel emptyDeckError = new JLabel();
    private final JButton study = new FormattedButton("Study");
    private final JButton delete = new FormattedButton("Delete");

    private final CardLayout flashcardLayout = new CardLayout();
    private final JPanel flashcardPanel = new JPanel(flashcardLayout);

    private GetDeckController getDeckController = null;
    private GetAllDecksController getAllDecksController = null;
    private CreateFlashcardController createFlashcardController = null;
    private SaveDeckController saveDeckController = null;
    private DeleteFlashcardController deleteFlashcardController = null;

    private DefineHighlightedController defineHighlightedController = null;

    public DeckView(GetDeckViewModel getDeckViewModel) {
        this.getDeckViewModel = getDeckViewModel;
        this.getDeckViewModel.addListener(this);

        createDeckView();
    }

    // gui for deck view which lists the flashcards
    private void createDeckView() {
        this.setLayout(new BorderLayout(14, 14));
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        this.setBackground(AppTheme.BG_COLOR);

        this.add(createCenterPanel(), BorderLayout.CENTER);
        this.add(createToolBar(), BorderLayout.WEST);
    }

    public JPanel createToolBar() {
        // buttons
        JButton home = new FormattedButton();
        home.addActionListener(evt -> getAllDecksController.execute());
        study.addActionListener(evt -> getDeckController.execute(
                getDeckViewModel.getState().getDeckName(), "studyView"));

        JButton add = new FormattedButton("Add");
        add.addActionListener(evt -> createFlashcardController.switchToCreateFlashcardView(deckName.getText()));

        JButton save = new FormattedButton("Export");
        save.addActionListener(evt -> saveDeckController.execute(deckName.getText()));

        JButton saveByPath = new FormattedButton("Export As");
        saveByPath.addActionListener(evt -> {
            JFileChooser fileChooser = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());
            fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            int result = fileChooser.showSaveDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                saveDeckController.executeByPath(fileChooser.getSelectedFile().getName(),
                        fileChooser.getSelectedFile().getParent());
            }
        });

        delete.setEnabled(false);

        JPanel buttons = new JPanel();
        buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));
        buttons.setOpaque(false);
        buttons.add(home);
        buttons.add(Box.createVerticalStrut(10));
        buttons.add(study);
        buttons.add(Box.createVerticalStrut(10));
        buttons.add(add);
        buttons.add(Box.createVerticalStrut(10));
        buttons.add(save);
        buttons.add(Box.createVerticalStrut(10));
        buttons.add(saveByPath);
        buttons.add(Box.createVerticalStrut(10));
        buttons.add(delete);


        // toolBar
        JPanel toolBar = new JPanel(new BorderLayout());
        toolBar.setOpaque(false);
        toolBar.add(buttons, BorderLayout.NORTH);
        return toolBar;
    }

    public JPanel createCenterPanel() {
        // error text
        emptyDeckError.setFont(new Font(AppTheme.FONT_NAME, Font.PLAIN, AppTheme.FONT_SIZE));
        emptyDeckError.setForeground(AppTheme.TEXT_PRIMARY);
        emptyDeckError.setHorizontalAlignment(SwingConstants.CENTER);

        // title panel
        deckName.setFont(new Font(AppTheme.FONT_NAME, Font.BOLD, AppTheme.FONT_SIZE_TITLE));
        deckName.setForeground(AppTheme.TEXT_PRIMARY);
        cardCount.setFont(new Font(AppTheme.FONT_NAME, Font.PLAIN, AppTheme.FONT_SIZE));
        cardCount.setFont(new Font(AppTheme.FONT_NAME, Font.PLAIN, AppTheme.FONT_SIZE));
        cardCount.setForeground(AppTheme.TEXT_SECONDARY);

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        titlePanel.setOpaque(false);
        titlePanel.add(deckName);
        titlePanel.add(cardCount);

        flashcardPanel.setOpaque(false);
        flashcardPanel.add(createScrollPane(), "DECK");
        flashcardPanel.add(emptyDeckError, "EMPTY");

        JPanel centerPanel = new JPanel(new BorderLayout(14, 14));
        centerPanel.setOpaque(false);
        centerPanel.add(titlePanel, BorderLayout.NORTH);
        centerPanel.add(flashcardPanel, BorderLayout.CENTER);

        return centerPanel;
    }

    public JScrollPane createScrollPane() {
        // list of flashcards
        JList<SwingDeck> flashcards = new JList<>(deckModel) {
            // used so JList will wrap text and resize with the window
            @Override
            public boolean getScrollableTracksViewportWidth() { return true; }
        };
        flashcards.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        flashcards.addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                delete.setEnabled(flashcards.getSelectedValue() != null);
            }
        });
        delete.addActionListener(event -> {
            SwingDeck selectedFlashcard = flashcards.getSelectedValue();

            if (selectedFlashcard == null) {
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this flashcard?",
                    "Delete Flashcard",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                deleteFlashcardController.execute(
                        deckName.getText(),
                        selectedFlashcard.getQuestion()
                );

                getDeckController.execute(deckName.getText(), "deckView");
            }
        });
        flashcards.setBackground(AppTheme.BG_COLOR);
        flashcards.setCellRenderer(new SwingDeckRenderer());

        // Forces JList to recalculate row height when window is resized
        flashcards.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                flashcards.setFixedCellHeight(10);  // dummy value
                flashcards.setFixedCellHeight(-1);  // makes it recalculate height
            }
        });

        flashcards.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    // get closest index in JList to mouseclick
                    int index = flashcards.locationToIndex(e.getPoint());
                    if (index == -1) { return; }

                    // check if mouseclick is within list item
                    Rectangle cellBounds = flashcards.getCellBounds(index, index);
                    if (cellBounds == null || !cellBounds.contains(e.getPoint())) { return; }

                    // get word from SwingDeckRenderer
                    SwingDeck deck = deckModel.getElementAt(index);
                    SwingDeckRenderer renderer = (SwingDeckRenderer) flashcards.getCellRenderer();
                    String clickedWord = renderer.getWordAtPoint(
                            flashcards, deck, index, e.getPoint(), cellBounds
                    );

                    // check that clickedWord is not whitespace
                    if (clickedWord != null && !clickedWord.isEmpty()) {
                        showDefinePopup(flashcards, e.getX(), e.getY(), clickedWord);
                    }
                }
            }
        });

        // scroll pane
        JScrollPane scrollPane = new JScrollPane(flashcards);
        scrollPane.setBorder(BorderFactory.createLineBorder(AppTheme.BORDER_COLOR, 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(12); // makes scrolling smoother
        scrollPane.setBorder(null);

        return scrollPane;
    }

    @Override
    public void stateChanged() {
        GetDeckState state = getDeckViewModel.getState();

        // give error pop up if the deck could not be retrieved
        if (state.getDeckError() != null) {
            JOptionPane.showMessageDialog(this, getDeckViewModel.getState().getDeckError());
            return;
        }

        deckName.setText(state.getDeckName());
        cardCount.setText(state.getFlashcardCountText());
        deckModel.clear();

        if (state.getDeckEmptyError() != null) {
            emptyDeckError.setText(state.getDeckEmptyError());
            study.setEnabled(false);
            flashcardLayout.show(flashcardPanel, "EMPTY");
        } else {
            updateDeckModel(state.getFlashcards());
            study.setEnabled(true);
            flashcardLayout.show(flashcardPanel, "DECK");
        }
    }

    @Override
    public void saveUpdate() {
        SaveDeckState state = saveDeckViewModel.getState();

        if (state.getSuccess()) {
            JOptionPane.showMessageDialog(this, state.getSuccessString());
        }
        else {
            JOptionPane.showMessageDialog(this, state.getDeckError());
        }
    }

    private void updateDeckModel(List<Map<String, String>> list) {
        for (Map<String, String> card : list) {
            for (Map.Entry<String, String> info : card.entrySet()) {
                deckModel.addElement(new SwingDeck(info.getKey(), info.getValue()));
            }
        }
    }

    public void setGetDeckController(GetDeckController getDeckController) {
        this.getDeckController = getDeckController;
    }

    public void setGetAllDecksController(GetAllDecksController getAllDecksController) {
        this.getAllDecksController = getAllDecksController;
    }

    public void setCreateFlashcardController(CreateFlashcardController createFlashcardController) {
        this.createFlashcardController = createFlashcardController;
    }

    public void setSaveDeckController(SaveDeckController saveDeckController) {
        this.saveDeckController = saveDeckController;
    }

    public void setDeleteFlashcardController(DeleteFlashcardController deleteFlashcardController) {
        this.deleteFlashcardController = deleteFlashcardController;
    }

    public void setDefineHighlightedController(DefineHighlightedController defineHighlightedController) {
        this.defineHighlightedController = defineHighlightedController;
    }

    public void addSaveDeckViewModel(SaveDeckViewModel saveDeckViewModel) {
        this.saveDeckViewModel = saveDeckViewModel;
        this.saveDeckViewModel.addListener(this);
    }

    private void showDefinePopup(Component invoker, int x, int y, String word) {
        JPopupMenu popupMenu = new JPopupMenu();

        JMenuItem defineWordItem = new JMenuItem("Define \"" + word + "\"");
        defineWordItem.setFont(new Font(AppTheme.FONT_NAME, Font.PLAIN, AppTheme.FONT_SIZE_BUTTON));
        defineWordItem.setForeground(AppTheme.TEXT_SECONDARY);
        defineWordItem.setBackground(AppTheme.BG_SECONDARY);
        defineWordItem.setOpaque(true);

        defineWordItem.addActionListener(event -> {
            // TODO: call controller here to execute API use case

            JDialog defineHighlightedDialog = new JDialog();
            defineHighlightedDialog.setContentPane();

            System.out.println("Dictionary API for " + word);
        });

        popupMenu.add(defineWordItem);
        popupMenu.show(invoker, x, y);
    }
}
