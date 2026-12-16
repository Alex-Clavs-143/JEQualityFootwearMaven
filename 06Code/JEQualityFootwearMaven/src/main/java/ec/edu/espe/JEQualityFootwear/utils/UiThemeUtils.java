package ec.edu.espe.JEQualityFootwear.utils;

import ec.edu.espe.JEQualityFootwear.controller.SystemController;
import ec.edu.espe.JEQualityFootwear.model.Person;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

public final class UiThemeUtils {

    public static final Color WINE_DARK = new Color(75, 15, 24);
    public static final Color WINE_MAIN = new Color(109, 25, 36);
    public static final Color WINE_SOFT = new Color(246, 224, 228);
    public static final Color CREAM_BG = new Color(248, 245, 242);
    public static final Color GOLD_MAIN = new Color(196, 152, 59);
    public static final Color GOLD_SOFT = new Color(238, 221, 182);
    public static final Color TEXT_DARK = new Color(58, 42, 40);

    private UiThemeUtils() {
    }

    public static void styleTableHeader(JTable table) {
        if (table == null || table.getTableHeader() == null) {
            return;
        }
        table.getTableHeader().setBackground(WINE_MAIN);
        table.getTableHeader().setForeground(Color.WHITE);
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
        item.setFont(new Font("Segoe UI", Font.BOLD, 12));
        item.setCursor(new Cursor(Cursor.HAND_CURSOR));
        item.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                item.setBackground(WINE_MAIN);
                item.setForeground(Color.WHITE);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!(item instanceof JMenu menu && menu.isSelected())) {
                    item.setBackground(Color.WHITE);
                    item.setForeground(TEXT_DARK);
                }
            }
        });
        if (item instanceof JMenu menu) {
            JPopupMenu popup = menu.getPopupMenu();
            if (popup != null) {
                popup.setBorder(BorderFactory.createLineBorder(WINE_MAIN, 1));
            }
            menu.addMenuListener(new MenuListener() {
                @Override
                public void menuSelected(MenuEvent e) {
                    menu.setBackground(WINE_MAIN);
                    menu.setForeground(Color.WHITE);
                }

                @Override
                public void menuDeselected(MenuEvent e) {
                    menu.setBackground(Color.WHITE);
                    menu.setForeground(TEXT_DARK);
                }

                @Override
                public void menuCanceled(MenuEvent e) {
                    menu.setBackground(Color.WHITE);
                    menu.setForeground(TEXT_DARK);
                }
            });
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
        tabbedPane.setBorder(BorderFactory.createEmptyBorder());
        tabbedPane.setUI(new javax.swing.plaf.basic.BasicTabbedPaneUI() {
            @Override
            protected int calculateTabAreaHeight(int tabPlacement, int runCount, int maxTabHeight) {
                return 0;
            }

            @Override
            protected int calculateTabAreaWidth(int tabPlacement, int vertRunCount, int maxTabWidth) {
                return 0;
            }

            @Override
            protected void paintTabArea(Graphics g, int tabPlacement, int selectedIndex) {
            }

            @Override
            protected void paintContentBorder(Graphics g, int tabPlacement, int selectedIndex) {
            }
        });
    }

    public static void applyComboWineRenderer(Container container) {
        if (container == null) {
            return;
        }
        for (Component comp : container.getComponents()) {
            if (comp instanceof JComboBox<?> combo) {
                styleComboBox(combo);
            } else if (comp instanceof Container child) {
                applyComboWineRenderer(child);
            }
        }
    }

    public static void styleComboBox(JComboBox<?> combo) {
        if (combo == null) {
            return;
        }
        combo.setBackground(Color.WHITE);
        combo.setForeground(TEXT_DARK);
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                lbl.setOpaque(true);
                lbl.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
                lbl.setBackground(isSelected ? WINE_MAIN : Color.WHITE);
                lbl.setForeground(isSelected ? Color.WHITE : TEXT_DARK);
                return lbl;
            }
        });
    }

    public static void applyWineOptionPaneTheme() {
        UIManager.put("OptionPane.background", CREAM_BG);
        UIManager.put("Panel.background", CREAM_BG);
        UIManager.put("OptionPane.messageForeground", TEXT_DARK);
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

    public static String showStyledInput(Component parent, String message, String initialValue) {
        applyWineOptionPaneTheme();
        Object res = JOptionPane.showInputDialog(parent, message, "Calzado Jorge Enriquez",
                JOptionPane.PLAIN_MESSAGE, null, null, initialValue);
        return res != null ? res.toString() : null;
    }

    public static void showStyledDialog(Component parent, String message, String title, int messageType) {
        applyWineOptionPaneTheme();
        JOptionPane.showMessageDialog(parent, message, title, messageType);
    }

    public static void openEditPersonDialog(Component parent, SystemController controller,
                                            Person person, String dialogTitle, Runnable onSuccess) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(CREAM_BG);
        panel.setPreferredSize(new Dimension(430, 235));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField txtId = new JTextField(person.getId());
        JTextField txtName = new JTextField(person.getName());
        JTextField txtPhone = new JTextField(person.getPhoneNumber());
        JTextField txtEmail = new JTextField(person.getEmail());
        JTextField txtUser = new JTextField(person.getUsername());

        String[] labels = {"Cedula (10 digitos):", "Nombre Completo:", "Telefono (10 digitos):", "Correo Electronico:", "Nombre de Usuario:"};
        JTextField[] fields = {txtId, txtName, txtPhone, txtEmail, txtUser};

        for (int i = 0; i < labels.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            gbc.weightx = 0.38;
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
            lbl.setForeground(TEXT_DARK);
            panel.add(lbl, gbc);

            gbc.gridx = 1;
            gbc.weightx = 0.62;
            fields[i].setFont(new Font("Segoe UI", Font.PLAIN, 12));
            fields[i].setBorder(BorderFactory.createLineBorder(WINE_MAIN, 1));
            panel.add(fields[i], gbc);
        }

        applyWineOptionPaneTheme();
        if (JOptionPane.showConfirmDialog(parent, panel, dialogTitle,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) {
            return;
        }

        String newId = txtId.getText().trim();
        String newName = txtName.getText().trim();
        String newPhone = txtPhone.getText().trim();
        String newEmail = txtEmail.getText().trim();
        String newUser = txtUser.getText().trim();

        if (!newId.matches("\\d{10}")) {
            showStyledDialog(parent, "La cedula debe tener exactamente 10 digitos numericos.", "Validacion de Cedula", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (controller.getSalesManagement().isIdTaken(newId, person)) {
            showStyledDialog(parent, "La cedula " + newId + " ya esta registrada en otro usuario.", "Cedula Duplicada", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!newPhone.matches("\\d{10}")) {
            showStyledDialog(parent, "El telefono debe tener exactamente 10 digitos numericos.", "Validacion de Telefono", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (controller.getSalesManagement().isPhoneTaken(newPhone, person)) {
            showStyledDialog(parent, "El telefono " + newPhone + " ya esta registrado en otro usuario.", "Telefono Duplicado", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (newName.isEmpty() || newEmail.isEmpty() || newUser.length() < 4) {
            showStyledDialog(parent, "Complete todos los campos correctamente (usuario minimo 4 caracteres).", "Validacion", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Person existingUser = controller.getSalesManagement().findPersonByIdOrUsername(newUser);
        if (existingUser != null && existingUser != person) {
            showStyledDialog(parent, "El nombre de usuario '" + newUser + "' ya esta en uso.", "Usuario Duplicado", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            person.setId(newId);
            person.setName(newName);
            person.setPhoneNumber(newPhone);
            person.setEmail(newEmail);
            person.setUsername(newUser);
            controller.saveAll();
            if (onSuccess != null) {
                onSuccess.run();
            }
            showStyledDialog(parent, "Datos actualizados correctamente en MongoDB.", "Exito", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            showStyledDialog(parent, ex.getMessage(), "Error de Validacion", JOptionPane.ERROR_MESSAGE);
        }
    }
}