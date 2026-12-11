package ec.edu.espe.JEQualityFootwear.utils;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public final class UiThemeUtils {

    public static final Color WINE_DARK = new Color(75, 15, 24);
    public static final Color WINE_MAIN = new Color(109, 25, 36);
    public static final Color WINE_SOFT = new Color(246, 224, 228);
    public static final Color GOLD_MAIN = new Color(196, 152, 59);
    public static final Color GOLD_SOFT = new Color(238, 221, 182);
    public static final Color TEXT_DARK = new Color(58, 42, 40);

    private UiThemeUtils() {
    }

    public static void styleTable(JTable table) {
        if (table == null) {
            return;
        }
        table.setRowHeight(28);
        table.setShowGrid(true);
        table.setGridColor(new Color(220, 210, 205));
        table.setSelectionBackground(new Color(238, 214, 218));
        table.setSelectionForeground(TEXT_DARK);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JTableHeader header = table.getTableHeader();
        if (header != null) {
            header.setReorderingAllowed(false);
            header.setPreferredSize(new Dimension(header.getPreferredSize().width, 32));
            header.setDefaultRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable tbl, Object val, boolean isSel, boolean hasFocus, int row, int col) {
                    JLabel lbl = (JLabel) super.getTableCellRendererComponent(tbl, val, isSel, hasFocus, row, col);
                    lbl.setBackground(WINE_MAIN);
                    lbl.setForeground(Color.WHITE);
                    lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
                    lbl.setHorizontalAlignment(JLabel.CENTER);
                    lbl.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 1, GOLD_MAIN));
                    lbl.setOpaque(true);
                    return lbl;
                }
            });
        }
    }

    public static void applyMenuHoverStyle(JMenuBar menuBar) {
        if (menuBar == null) {
            return;
        }
        menuBar.setOpaque(true);
        menuBar.setBackground(Color.WHITE);
        menuBar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, WINE_MAIN));
        for (int i = 0; i < menuBar.getMenuCount(); i++) {
            JMenu menu = menuBar.getMenu(i);
            if (menu != null) {
                styleMenuItemRecursive(menu);
            }
        }
    }

    private static void styleMenuItemRecursive(JMenuItem item) {
        item.setOpaque(true);
        item.setBackground(Color.WHITE);
        item.setForeground(TEXT_DARK);
        item.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                item.setBackground(WINE_MAIN);
                item.setForeground(Color.WHITE);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                item.setBackground(Color.WHITE);
                item.setForeground(TEXT_DARK);
            }
        });
        if (item instanceof JMenu menu) {
            JPopupMenu popup = menu.getPopupMenu();
            if (popup != null) {
                popup.setBorder(BorderFactory.createLineBorder(WINE_MAIN, 1));
            }
            for (int i = 0; i < menu.getItemCount(); i++) {
                JMenuItem child = menu.getItem(i);
                if (child != null) {
                    styleMenuItemRecursive(child);
                }
            }
        }
    }

    public static void hideTabbedPaneHeaders(JTabbedPane tabbedPane) {
        if (tabbedPane == null) {
            return;
        }
        tabbedPane.setUI(new javax.swing.plaf.basic.BasicTabbedPaneUI() {
            @Override
            protected int calculateTabAreaHeight(int tabPlacement, int runCount, int maxTabHeight) {
                return 0;
            }
        });
    }

    public static void applyWineOptionPaneTheme(Container root) {
        if (root == null) {
            return;
        }
        if (root instanceof AbstractButton btn) {
            btn.setBackground(GOLD_SOFT);
            btn.setForeground(TEXT_DARK);
            btn.setFocusPainted(false);
        }
        for (Component c : root.getComponents()) {
            if (c instanceof Container child) {
                applyWineOptionPaneTheme(child);
            }
        }
    }
}