package view;

import interface_adapter.create_deck.CreateDeckController;
import interface_adapter.get_all_decks.GetAllDecksController;
import interface_adapter.get_all_decks.GetAllDecksState;
import interface_adapter.get_all_decks.GetAllDecksViewModel;
import interface_adapter.delete_deck.DeleteDeckController;

import interface_adapter.get_all_decks.GetAllDecksViewModelListener;
import interface_adapter.get_all_saved_decks.GetAllSavedDecksController;
import interface_adapter.get_deck.GetDeckController;
import interface_adapter.save_deck.SaveDeckController;
import interface_adapter.save_deck.SaveDeckState;
import interface_adapter.save_deck.SaveDeckViewModel;
import interface_adapter.save_deck.SaveDeckViewModelListener;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileSystemView;
import java.awt.*;
import java.util.Map;

/**
 * The View for when the user is viewing all the flashcard decks.
 */
public class HomescreenView extends JPanel implements GetAllDecksViewModelListener, SaveDeckViewModelListener {

    private final GetAllDecksViewModel getAllDecksViewModel;
    private SaveDeckViewModel saveDeckViewModel;

    // Used for the scroll pane
    private final DefaultListModel<SwingDeck> deckListModel = new DefaultListModel<>();
    private final JLabel getAllDecksErrorField = new JLabel();
    private final CardLayout centerLayout = new CardLayout();
    private final JPanel centerPanel = new JPanel(centerLayout);

    // buttons
    private final JButton viewButton;
    private final JButton studyButton;
    private final JButton createDeckButton;
    private final JButton importButton;
    private final JButton deleteButton;
    private final JButton exportButton;
    private final JButton exportAsButton;

    // controllers
    private GetDeckController getDeckController = null;
    private GetAllDecksController getAllDecksController = null;
    private CreateDeckController createDeckController = null;
    private GetAllSavedDecksController getAllSavedDecksController = null;
    private DeleteDeckController deleteDeckController = null;
    private SaveDeckController saveDeckController = null;

    // Class used for swing JList
    static class SwingDeck {
        private final String name;
        private final int count;

        SwingDeck(String name, int count) {
            this.name = name;
            this.count = count;
        }

        public String getName() { return name; }
        public int getCount() { return count; }
    }

    public HomescreenView(GetAllDecksViewModel getAllDecksViewModel) {
        this.getAllDecksViewModel = getAllDecksViewModel;
        this.getAllDecksViewModel.addListener(this);

        this.centerPanel.setOpaque(false);
        this.centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 100, 10, 100));

        // title text
        final JLabel title = new JLabel("Select Flashcard Deck");
        title.setFont(new Font(AppTheme.FONT_NAME, Font.BOLD, AppTheme.FONT_SIZE_TITLE));
        title.setForeground(AppTheme.TEXT_PRIMARY);

        // error text for when there are no available decks
        getAllDecksErrorField.setFont(new Font(AppTheme.FONT_NAME, Font.PLAIN, AppTheme.FONT_SIZE));
        getAllDecksErrorField.setForeground(AppTheme.TEXT_PRIMARY);
        getAllDecksErrorField.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(getAllDecksErrorField, "EMPTY");

        // list of decks
        JList<SwingDeck> deckList = new JList<>(deckListModel);
        deckList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        deckList.setBackground(AppTheme.CARD_COLOR);
        deckList.setCellRenderer(new SwingDeckRenderer());

        // scroll pane
        JScrollPane scrollPane = new JScrollPane(deckList);
        scrollPane.setBorder(BorderFactory.createLineBorder(AppTheme.BORDER_COLOR, 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(12); // makes scrolling smoother
        scrollPane.setVisible(false);
        centerPanel.add(scrollPane, "LIST");

        // view button
        viewButton = new FormattedButton("View");
        viewButton.setEnabled(false); // Disable button until an item is selected
        viewButton.addActionListener(evt ->
                getDeckController.execute(deckList.getSelectedValue().getName(), "deckView"));

        // study button
        studyButton = new FormattedButton("Study");
        studyButton.setEnabled(false); // Disable button until an item is selected
        studyButton.addActionListener(evt ->
                getDeckController.execute(deckList.getSelectedValue().getName(), "studyView"));

        // create deck button
        createDeckButton = new FormattedButton("Create Deck");
        createDeckButton.setEnabled(true); // Enabled by default
        createDeckButton.addActionListener(evt ->
            createDeckController.switchToCreateDeckView());

        // import button
        importButton = new FormattedButton("Import");
        importButton.setEnabled(true); // Enabled by default
        importButton.addActionListener(evt ->
            { getAllSavedDecksController.execute(); getAllSavedDecksController.switchToImportView();});

        // delete deck button and its listener
        deleteButton = new FormattedButton("Delete");
        deleteButton.setEnabled(false);

        deleteButton.addActionListener(evt -> {
            SwingDeck selectedDeck = deckList.getSelectedValue();

            if (selectedDeck != null) {
                int result = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete the deck \""
                                + selectedDeck.getName() + "\"?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

                if (result == JOptionPane.YES_OPTION) {
                    deleteDeckController.execute(selectedDeck.getName());
                    getAllDecksController.execute();
                }
            }
        });

        // export button
        exportButton = new FormattedButton("Export");
        exportButton.setEnabled(false); // Disable button until an item is selected
        exportButton.addActionListener(evt ->
                saveDeckController.execute(deckList.getSelectedValue().getName()));

        // export as button
        exportAsButton = new FormattedButton("Export As");
        exportAsButton.setEnabled(false); // Disable button until an item is selected
        exportAsButton.addActionListener(evt -> {
            JFileChooser fileChooser = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());
            fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            int result = fileChooser.showSaveDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                saveDeckController.executeByPath(fileChooser.getSelectedFile().getName(),
                        fileChooser.getSelectedFile().getParent());
            }
        });

        // enable viewButton, studyButton, deleteButton, exportButton, and exportAsButton when a Deck is selected
        deckList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                boolean selected = deckList.getSelectedValue() != null;

                viewButton.setEnabled(selected);
                studyButton.setEnabled(selected);
                deleteButton.setEnabled(selected);
                exportButton.setEnabled(selected);
                exportAsButton.setEnabled(selected);
            }
        });

        // footer panel
        JPanel footerPanel = new JPanel();
        footerPanel.setLayout(new BoxLayout(footerPanel, BoxLayout.LINE_AXIS));
        footerPanel.setBackground(AppTheme.BG_COLOR);

        footerPanel.add(createDeckButton);
        footerPanel.add(Box.createHorizontalStrut(10));
        footerPanel.add(importButton);
        footerPanel.add(Box.createHorizontalStrut(10));
        footerPanel.add(deleteButton);
        footerPanel.add(Box.createHorizontalStrut(10));
        footerPanel.add(exportButton);
        footerPanel.add(Box.createHorizontalStrut(10));
        footerPanel.add(exportAsButton);

        footerPanel.add(Box.createHorizontalGlue());
        footerPanel.add(viewButton);
        footerPanel.add(Box.createHorizontalStrut(10));
        footerPanel.add(studyButton);

        centerLayout.show(centerPanel, "LIST");

        this.setLayout(new BorderLayout(100, 14));
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        this.setBackground(AppTheme.BG_COLOR);
        this.add(title, BorderLayout.NORTH);
        this.add(centerPanel, BorderLayout.CENTER);
        this.add(footerPanel, BorderLayout.SOUTH);
    }

    // Sets the format of each Deck in the list
    static class SwingDeckRenderer extends JPanel implements ListCellRenderer<SwingDeck> {
        private final JLabel nameLabel = new JLabel();
        private final JLabel countLabel = new JLabel();

        SwingDeckRenderer() {
            setLayout(new BorderLayout(200, 0));
            setBorder(new EmptyBorder(10, 14, 10, 14));

            nameLabel.setFont(new Font(AppTheme.FONT_NAME, Font.PLAIN, AppTheme.FONT_SIZE));
            nameLabel.setForeground(AppTheme.TEXT_PRIMARY);

            countLabel.setFont(new Font(AppTheme.FONT_NAME, Font.PLAIN, AppTheme.FONT_SIZE_SMALL));
            countLabel.setBorder(new EmptyBorder(3, 10, 3, 10));

            add(nameLabel, BorderLayout.CENTER);
            add(countLabel, BorderLayout.EAST);
        }

        @Override
        public Component getListCellRendererComponent(
                JList<? extends SwingDeck> list, SwingDeck deck, int index,
                boolean isSelected, boolean cellHasFocus) {

            nameLabel.setText(deck.getName());
            countLabel.setText(deck.getCount() + " cards");

            if (isSelected) {
                setBackground(AppTheme.SELECTION_BG);
                nameLabel.setFont(new Font(AppTheme.FONT_NAME, Font.BOLD, AppTheme.FONT_SIZE));
                nameLabel.setForeground(AppTheme.PRIMARY_COLOR);
                countLabel.setBackground(AppTheme.PRIMARY_COLOR);
                countLabel.setForeground(AppTheme.PRIMARY_COLOR);
            } else {
                setBackground(AppTheme.CARD_COLOR);
                nameLabel.setFont(new Font(AppTheme.FONT_NAME, Font.PLAIN, AppTheme.FONT_SIZE));
                nameLabel.setForeground(AppTheme.TEXT_PRIMARY);
                countLabel.setBackground(AppTheme.BG_SECONDARY);
                countLabel.setForeground(AppTheme.TEXT_PRIMARY);
            }

            // spacing between rows
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, AppTheme.BG_COLOR),
                    new EmptyBorder(10, 14, 10, 14)
            ));
            return this;
        }
    }

    @Override
    public void stateChanged() {
        if (getAllDecksViewModel.getState().getGetAllDecksError() != null) {
            getAllDecksErrorField.setText(getAllDecksViewModel.getState().getGetAllDecksError());
            centerLayout.show(centerPanel, "EMPTY");
        } else {
            setFields(getAllDecksViewModel.getState());
            centerLayout.show(centerPanel, "LIST");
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

    private void setFields(GetAllDecksState state) {
        Map<String, Integer> map = state.getDecks();
        deckListModel.clear();

        if (map != null) {
            for (Map.Entry<String, Integer> deck : map.entrySet()) {
                deckListModel.addElement(new SwingDeck(deck.getKey(), deck.getValue()));
            }
        }
    }

    public void setGetAllDecksController(GetAllDecksController getAllDecksController) {
        this.getAllDecksController = getAllDecksController;
    }

    public void setGetDeckController(GetDeckController getDeckController) {
        this.getDeckController = getDeckController;
    }

    public void setCreateDeckController(CreateDeckController createDeckController) {
        this.createDeckController = createDeckController;
    }

    public void setGetAllSavedDecksController(GetAllSavedDecksController getAllSavedDecksController) {
        this.getAllSavedDecksController = getAllSavedDecksController;
    }

    public void setDeleteDeckController(DeleteDeckController deleteDeckController) {
        this.deleteDeckController = deleteDeckController;
    }

    public void setSaveDeckController(SaveDeckController saveDeckController) {
        this.saveDeckController = saveDeckController;
    }

    public void addSaveDeckViewModel(SaveDeckViewModel saveDeckViewModel) {
        this.saveDeckViewModel = saveDeckViewModel;
        this.saveDeckViewModel.addListener(this);
    }

    public void initialExecuteGetAllDecks() {
        getAllDecksController.execute();
    }
}
