package view;

import interface_adapter.get_all_decks.GetAllDecksController;
import interface_adapter.get_all_saved_decks.GetAllSavedDecksController;
import interface_adapter.get_all_saved_decks.GetAllSavedDecksState;
import interface_adapter.get_all_saved_decks.GetAllSavedDecksViewModel;
import interface_adapter.get_all_saved_decks.GetAllSavedDecksViewModelListener;
import interface_adapter.import_deck.ImportDeckController;
import interface_adapter.import_deck.ImportDeckState;
import interface_adapter.import_deck.ImportDeckViewModel;
import interface_adapter.import_deck.ImportDeckViewModelListener;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileSystemView;
import java.awt.*;

/**
 * The View for when the user is importing decks from file.
 */
public class ImportView extends JPanel implements GetAllSavedDecksViewModelListener,
                                                  ImportDeckViewModelListener {

    private final GetAllSavedDecksViewModel getAllSavedDecksViewModel;
    private final ImportDeckViewModel importDeckViewModel;

    private final DefaultListModel<String> fileListModel = new DefaultListModel<>();
    private final JLabel getAllSavedDecksErrorField = new JLabel();
    private final CardLayout centerLayout = new CardLayout();
    private final JPanel centerPanel = new JPanel(centerLayout);

    private JList<String> fileList;

    private GetAllSavedDecksController getAllSavedDecksController;
    private ImportDeckController importDeckController;
    private GetAllDecksController getAllDecksController;

    public ImportView(GetAllSavedDecksViewModel getAllSavedDecksViewModel,
                      ImportDeckViewModel importDeckViewModel) {
        this.getAllSavedDecksViewModel = getAllSavedDecksViewModel;
        this.getAllSavedDecksViewModel.addListener(this);

        this.importDeckViewModel = importDeckViewModel;
        this.importDeckViewModel.addListener(this);

        createImportView();
    }

    private void createImportView() {
        this.setLayout(new BorderLayout(100, 14));
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        this.setBackground(AppTheme.BG_COLOR);

        this.add(createTitle(), BorderLayout.NORTH);
        this.add(createCenterPanel(), BorderLayout.CENTER);
        this.add(createFooter(), BorderLayout.SOUTH);
    }

    private JLabel createTitle() {
        final JLabel title = new JLabel("Select Saved Flashcard Deck");
        title.setFont(new Font(AppTheme.FONT_NAME, Font.BOLD, AppTheme.FONT_SIZE_TITLE));
        title.setForeground(AppTheme.TEXT_PRIMARY);

        return title;
    }

    private JPanel createCenterPanel() {
        // Error text for when there are no valid files in the subdirectory
        getAllSavedDecksErrorField.setFont(new Font(AppTheme.FONT_NAME, Font.PLAIN, AppTheme.FONT_SIZE));
        getAllSavedDecksErrorField.setForeground(AppTheme.TEXT_PRIMARY);
        getAllSavedDecksErrorField.setHorizontalAlignment(SwingConstants.CENTER);
        centerPanel.add(getAllSavedDecksErrorField, "EMPTY");

        // Create list of filenames
        fileList = new JList<>(fileListModel);
        fileList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        fileList.setBackground(AppTheme.CARD_COLOR);
        fileList.setCellRenderer(new FileRenderer());

        // Create scroll pane
        JScrollPane scrollPane = new JScrollPane(fileList);
        scrollPane.setBorder(BorderFactory.createLineBorder(AppTheme.BORDER_COLOR, 1));
        scrollPane.getVerticalScrollBar().setUnitIncrement(12);
        scrollPane.setVisible(false);
        centerPanel.add(scrollPane, "LIST");

        centerLayout.show(centerPanel, "LIST");

        return centerPanel;
    }

    private JPanel createFooter() {
        // Create import button
        JButton importButton = new FormattedButton("Import");
        importButton.setEnabled(false); // Disable button until a file is selected
        importButton.addActionListener(evt ->
            importDeckController.execute(fileList.getSelectedValue()));

        // Create import from disk button
        JButton importFromDiskButton = new FormattedButton("Import from Disk");
        importFromDiskButton.setEnabled(true); // Enable button by default
        importFromDiskButton.addActionListener(evt -> {
            JFileChooser fileChooser = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());
            int result = fileChooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                importDeckController.executeByPath(fileChooser.getSelectedFile().toPath());
            }
        });

        // Create refresh button
        JButton refreshButton = new FormattedButton("Refresh");
        refreshButton.setEnabled(true); // Enable button by default
        refreshButton.addActionListener(evt -> getAllSavedDecksController.execute());

        // Create home button
        JButton homeButton = new FormattedButton("Home");
        homeButton.setEnabled(true); // Enable button by default
        homeButton.addActionListener(evt -> getAllDecksController.execute());

        // Enable import button when a file is selected
        fileList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                importButton.setEnabled(fileList.getSelectedValue() != null);
            }
        });

        // Create footer panel
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        footerPanel.setBackground(AppTheme.BG_COLOR);
        footerPanel.add(importButton);
        footerPanel.add(Box.createHorizontalStrut(10));
        footerPanel.add(importFromDiskButton);
        footerPanel.add(Box.createHorizontalStrut(10));
        footerPanel.add(refreshButton);
        footerPanel.add(Box.createHorizontalStrut(10));
        footerPanel.add(homeButton);

        return footerPanel;
    }

    static class FileRenderer extends JPanel implements ListCellRenderer<String> {
        private final JLabel nameLabel = new JLabel();

        public FileRenderer() {
            setLayout(new BorderLayout(200, 0));
            setBorder(new EmptyBorder(10, 14, 10, 14));

            nameLabel.setFont(new Font(AppTheme.FONT_NAME, Font.PLAIN, AppTheme.FONT_SIZE));
            nameLabel.setForeground(AppTheme.TEXT_PRIMARY);

            add(nameLabel, BorderLayout.CENTER);
        }

        @Override
        public Component getListCellRendererComponent(
                JList<? extends String> list, String file, int index, boolean isSelected, boolean cellHasFocus) {

            nameLabel.setText(file);

            if (isSelected) {
                setBackground(AppTheme.SELECTION_BG);
                nameLabel.setFont(new Font(AppTheme.FONT_NAME, Font.BOLD, AppTheme.FONT_SIZE));
                nameLabel.setForeground(AppTheme.PRIMARY_COLOR);
            }
            else {
                setBackground(AppTheme.CARD_COLOR);
                nameLabel.setFont(new Font(AppTheme.FONT_NAME, Font.PLAIN, AppTheme.FONT_SIZE));
                nameLabel.setForeground(AppTheme.TEXT_PRIMARY);
            }

            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, AppTheme.BG_COLOR),
                    new EmptyBorder(10, 14, 10, 14)
            ));
            return this;
        }
    }

    @Override
    public void stateChanged() {
        GetAllSavedDecksState state = getAllSavedDecksViewModel.getState();
        if (state.getSavedDecksError() != null) {
            getAllSavedDecksErrorField.setText(state.getSavedDecksError());
            centerLayout.show(centerPanel, "EMPTY");
        }
        else {
            fileListModel.clear();
            if (state.getFiles() != null) {
                for (String file : state.getFiles()) {
                    fileListModel.addElement(file);
                }
            }
        }
    }

    @Override
    public void importUpdate() {
        ImportDeckState state = importDeckViewModel.getState();

        if (state.getSuccess()) {
            JOptionPane.showMessageDialog(this, state.getSuccessString());
        }
        else {
            JOptionPane.showMessageDialog(this, state.getErrorMessage());
        }
    }

    public void setGetAllSavedDecksController(GetAllSavedDecksController getAllSavedDecksController) {
        this.getAllSavedDecksController = getAllSavedDecksController;
    }

    public void setImportDeckController(ImportDeckController importDeckController) {
        this.importDeckController = importDeckController;
    }

    public void setGetAllDecksController(GetAllDecksController getAllDecksController) {
        this.getAllDecksController = getAllDecksController;
    }
}
