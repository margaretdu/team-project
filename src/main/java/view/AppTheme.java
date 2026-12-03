package view;

import java.awt.*;

/**
 * Class used to specify color scheme across views
 */
public final class AppTheme {
    // Color
    public static final Color BG_COLOR = new Color(246, 248, 252); // off-white
    public static final Color CARD_COLOR = Color.WHITE;
    public static final Color PRIMARY_COLOR = new Color(58, 78, 129); // dark navy blue
    public static final Color SELECTION_BG = new Color(254, 249, 215); // pale yellow
    public static final Color TEXT_PRIMARY = new Color(24, 34, 62); // very dark navy blue
    public static final Color BG_SECONDARY = new Color(198, 208, 225); // blue gray
    public static final Color BORDER_COLOR = new Color(228, 218, 175); // yellow gray
    public static final Color TEXT_SECONDARY = new Color(102, 114, 142); // dark blue gray

    // Text
    public static final String FONT_NAME = "Segoe UI";
    public static final Integer FONT_SIZE = 14;
    public static final Integer FONT_SIZE_BUTTON = 13;
    public static final Integer FONT_SIZE_SMALL = 12;
    public static final Integer FONT_SIZE_TITLE = 18;
    public static final Integer FONT_SIZE_FLASHCARD = 22;

    private AppTheme() { }
}
