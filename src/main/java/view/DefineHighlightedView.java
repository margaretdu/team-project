package view;

import interface_adapter.define_highlighted.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;

/**
 * DefineHighlighted view.
 */
public class DefineHighlightedView extends JPanel implements ActionListener, DefineHighlightedViewModelListener {

    private final DefineHighlightedViewModel defineHighlightedViewModel;
    private DefineHighlightedController defineHighlightedController = null;

    private JLabel title_label = new JLabel();
    private JTextArea definition = new JTextArea(4, 10);
    private JDialog popup_dialog;

    public DefineHighlightedView(DefineHighlightedViewModel defineHighlightedViewModel) {
        this.defineHighlightedViewModel = defineHighlightedViewModel;
        defineHighlightedViewModel.addListener(this);
        DefineHighlightedState state = defineHighlightedViewModel.getState();

        definition.setWrapStyleWord(true);
        definition.setLineWrap(true);

        fillLabelText(state);
        renderLabels();
    }

    @Override
    public void stateChanged() {
        DefineHighlightedState state = defineHighlightedViewModel.getState();
        fillLabelText(state);
        renderLabels();
        renderDialog();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }

    public void setDefineHighlightedController(DefineHighlightedController controller) {
        this.defineHighlightedController = controller;
    }

    private void fillLabelText(DefineHighlightedState state) {

        if (state.getError() == null || state.getError().isEmpty()) {
            String word = state.getWord();
            String definition = state.getDefinition();

            this.title_label.setText("Definition of " + word + ":");
            this.definition.setText(definition);

        } else {
            this.title_label.setText("Error defining word");
            this.definition.setText("There was an error in defining this word: " + state.getError());
        }
    }

    private void renderLabels() {
        this.setLayout(new BorderLayout(50, 7));
        this.setBorder(new EmptyBorder(20, 20, 20, 20));
        this.setBackground(AppTheme.BG_COLOR);
        this.add(title_label, BorderLayout.NORTH);
        this.add(this.definition, BorderLayout.CENTER);

        // title label formatting
        title_label.setFont(new Font(AppTheme.FONT_NAME, Font.BOLD, AppTheme.FONT_SIZE_TITLE));
        title_label.setForeground(AppTheme.TEXT_PRIMARY);

        // definition text area formatting
        definition.setFont(new Font(AppTheme.FONT_NAME, Font.BOLD, AppTheme.FONT_SIZE_SMALL));
        definition.setForeground(AppTheme.TEXT_PRIMARY);
        definition.setEditable(false);
        definition.setColumns(30);
    }

    private void renderDialog() {
        if (popup_dialog == null) {
            popup_dialog = new JDialog((Frame) null, "Definition");
            popup_dialog.setContentPane(this);
        }

        popup_dialog.pack();
        popup_dialog.setLocation(MouseInfo.getPointerInfo().getLocation());

        // set popup icon image
        URL iconURL = getClass().getResource("/StudyWizardIcon.png");
        if (iconURL != null) {
            ImageIcon icon = new ImageIcon(iconURL);
            popup_dialog.setIconImage(icon.getImage());
        }

        popup_dialog.setVisible(true);
        popup_dialog.toFront();
    }

}
